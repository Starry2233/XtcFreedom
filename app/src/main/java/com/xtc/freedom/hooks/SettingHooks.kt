package com.xtc.freedom.hooks

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Intent
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers

/**
 * com.xtc.setting 进程所有 hook（默认开启，不可关闭）
 *
 * 1. DevMainActivity — 底部添加"Open Native Android DevSettings"
 * 2. AboutActivity — Android 版本点7次启动彩蛋
 * 3. AboutActivity — 添加 Chip ID / Watch ID / 绑定号
 */
object SettingHooks {

    private const val TAG = "XtcFreedom[Setting]"

    fun apply(classLoader: ClassLoader?) {
        if (classLoader == null) {
            Log.w(TAG, "No classLoader, skipping setting hooks")
            return
        }
        hookDevMainActivity(classLoader)
        hookAboutActivity(classLoader)
        Log.i(TAG, "All setting hooks installed")
    }

    // =============================================================
    // 1. 开发者选项底部添加 "Open Native Android DevSettings"
    // =============================================================
    private fun hookDevMainActivity(cl: ClassLoader) {
        try {
            val devCls = XposedHelpers.findClass("com.xtc.setting.development.DevMainActivity", cl)
            XposedBridge.hookAllMethods(devCls, "onCreate", object : XC_MethodHook() {
                override fun afterHookedMethod(param: MethodHookParam) {
                    try {
                        val activity = param.thisObject as Activity
                        val id = activity.resources.getIdentifier("rii_set_inputmethod", "id", activity.packageName)
                        val anchor = activity.findViewById<View>(id) ?: return
                        val parent = anchor.parent as? ViewGroup ?: return
                        addDevSettingsEntry(activity, parent)
                        // 1b. 开发者选项标题点7次 → 彩蛋
                        addDevTitleEasterEgg(activity)
                    } catch (e: Throwable) {
                        Log.w(TAG, "addDevSettings error: ${e.message}")
                    }
                }
            })
        } catch (e: Throwable) {
            Log.w(TAG, "hookDevMainActivity failed: ${e.message}")
        }
    }

    private fun addDevSettingsEntry(activity: Activity, parent: ViewGroup) {
        // 从已有实例获取 RightIconItemWithExtraInfo 的运行时 class（绕过混淆名）
        try {
            val existingId = activity.resources.getIdentifier("rii_set_inputmethod", "id", activity.packageName)
            val existing = activity.findViewById<View>(existingId) ?: throw Exception("rii_set_inputmethod not found")
            val entryCls = existing.javaClass

            val entry = XposedHelpers.newInstance(entryCls, activity, null) as View
            // setLeftIconVisible(false, false)
            XposedHelpers.callMethod(entry, "setLeftIconVisible", false, false)
            val titleTv = XposedHelpers.callMethod(entry, "getTvTitle") as TextView
            titleTv.text = "Open Native Android DevSettings"
            val imgView = XposedHelpers.callMethod(entry, "getImageView") as? ImageView
            imgView?.setImageResource(activity.resources.getIdentifier("next_icon", "drawable", activity.packageName))

            entry.setOnClickListener {
                try {
                    val intent = Intent()
                    intent.setClassName("com.android.settings", "com.android.settings.Settings\$DevelopmentSettingsActivity")
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                    activity.startActivity(intent)
                } catch (_: Exception) {
                    try {
                        val intent = Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS")
                        activity.startActivity(intent)
                    } catch (_: Exception) {
                        Toast.makeText(activity, "未找到原生开发者选项", Toast.LENGTH_SHORT).show()
                    }
                }
            }

            val lp = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            lp.topMargin = (6 * activity.resources.displayMetrics.density).toInt()
            parent.addView(entry, lp)
        } catch (e: Throwable) {
            Log.w(TAG, "addDevSettingsEntry fallback: ${e.message}")
            // fallback: 纯 TextView
            val tv = TextView(activity)
            tv.text = "Open Native Android DevSettings"
            tv.setPadding(24, 24, 24, 24)
            tv.setOnClickListener {
                try {
                    val intent = Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS")
                    activity.startActivity(intent)
                } catch (_: Exception) {
                    Toast.makeText(activity, "未找到原生开发者选项", Toast.LENGTH_SHORT).show()
                }
            }
            val lp = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
            parent.addView(tv, lp)
        }
    }

    // =============================================================
    // 1b. 开发者选项标题 7 击彩蛋
    // =============================================================
    private fun addDevTitleEasterEgg(activity: Activity) {
        try {
            val titleId = activity.resources.getIdentifier("tv_setting_item_title", "id", activity.packageName)
            val titleView = activity.findViewById<View>(titleId) ?: return
            var tapCount = 0
            titleView.setOnClickListener {
                tapCount++
                if (tapCount >= 7) {
                    tapCount = 0
                    val action = (0 until 5).random()
                    when (action) {
                        0 -> {
                            try {
                                val intent = Intent(Intent.ACTION_VIEW, android.net.Uri.parse("https://gnu.org"))
                                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                                activity.startActivity(intent)
                            } catch (_: Exception) {
                                Toast.makeText(activity, "https://gnu.org", Toast.LENGTH_SHORT).show()
                            }
                        }
                        1 -> {
                            try {
                                val intent = Intent(Intent.ACTION_VIEW, android.net.Uri.parse("https://keepxtcopen.github.io"))
                                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                                activity.startActivity(intent)
                            } catch (_: Exception) {
                                Toast.makeText(activity, "https://keepxtcopen.github.io", Toast.LENGTH_SHORT).show()
                            }
                        }
                        2 -> Toast.makeText(activity, "Hello, Free Software World!", Toast.LENGTH_SHORT).show()
                        3 -> Toast.makeText(activity, "All tyrants hooked!", Toast.LENGTH_SHORT).show()
                        4 -> Toast.makeText(activity, "仰望前方，开源的路无比漫长", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        } catch (e: Throwable) {
            Log.w(TAG, "addDevTitleEasterEgg failed: ${e.message}")
        }
    }

    // =============================================================
    // 2. AboutActivity — 彩蛋 + ChipID + WatchID + 绑定号
    // =============================================================
    private fun hookAboutActivity(cl: ClassLoader) {
        try {
            val aboutCls = XposedHelpers.findClass("com.xtc.setting.deviceinfo.AboutActivity", cl)
            XposedBridge.hookAllMethods(aboutCls, "onCreate", object : XC_MethodHook() {
                override fun afterHookedMethod(param: MethodHookParam) {
                    try {
                        val activity = param.thisObject as Activity
                        enhanceAboutActivity(activity)
                    } catch (e: Throwable) {
                        Log.w(TAG, "enhanceAboutActivity error: ${e.message}")
                    }
                }
            })
        } catch (e: Throwable) {
            Log.w(TAG, "hookAboutActivity failed: ${e.message}")
        }
    }

    private fun enhanceAboutActivity(activity: Activity) {
        val res = activity.resources
        val pkg = activity.packageName

        // 2a. Android 版本点 7 次 → 原生彩蛋
        val androidVerId = res.getIdentifier("settings_android_version", "id", pkg)
        val androidVerPref = activity.findViewById<View>(androidVerId)
        var easterCount = 0
        androidVerPref?.setOnClickListener {
            easterCount++
            if (easterCount >= 7) {
                easterCount = 0
                try {
                    val intent = Intent(Intent.ACTION_MAIN)
                    intent.setClassName("android", "com.android.internal.app.PlatLogoActivity")
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                    activity.startActivity(intent)
                } catch (_: Exception) {
                    Toast.makeText(activity, "无法启动彩蛋", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 2b. 在最后一个 Preference 后面添加 Chip ID / Watch ID / 绑定号
        val meidId = res.getIdentifier("settings_meid", "id", pkg)
        val meidPref = activity.findViewById<View>(meidId) ?: run {
            Log.w(TAG, "settings_meid not found")
            return
        }
        val parent = meidPref.parent as? ViewGroup ?: run {
            Log.w(TAG, "settings_meid parent not ViewGroup")
            return
        }
        val afterIndex = parent.indexOfChild(meidPref)
        val cl = activity.classLoader

        // 调试: 打印所有属性值
        val chipId = getSystemProp("ro.boot.xtc.chipid")
        val watchId = getSystemProp("persist.sys.watch.id")
        val bindNum = getSystemProp("ro.boot.bindnumber")
        val kernelVer = readKernelVersion()
        Log.i(TAG, "chipId='$chipId' watchId='$watchId' bindNum='$bindNum' kernel='$kernelVer'")

        // Chip ID — 默认隐藏，点击显示
        var chipRevealed = false
        val chipPref = createPreference(cl, activity, "Chip ID", "*************")
        chipPref.setOnClickListener {
            if (!chipRevealed) {
                chipRevealed = true
                updatePrefSummary(chipPref, chipId.ifEmpty { "N/A" })
            }
        }
        addCopySupport(activity, chipPref)
        parent.addView(chipPref, afterIndex + 1)

        // Watch ID
        val watchPref = createPreference(cl, activity, "Watch ID", watchId.ifEmpty { "N/A" })
        addCopySupport(activity, watchPref)
        parent.addView(watchPref, afterIndex + 2)

        // 绑定号
        val bindPref = createPreference(cl, activity, "绑定号", bindNum.ifEmpty { "N/A" })
        addCopySupport(activity, bindPref)
        parent.addView(bindPref, afterIndex + 3)

        // 内核版本
        val kernelPref = createPreference(cl, activity, "内核版本", kernelVer.ifEmpty { "N/A" })
        addCopySupport(activity, kernelPref)
        parent.addView(kernelPref, afterIndex + 4)

        // 2c. 所有 Preference 项支持长按复制
        val tvSummaryId = res.getIdentifier("tv_summary", "id", pkg)
        for (i in 0 until parent.childCount) {
            val child = parent.getChildAt(i)
            // 跳过非 Preference 的 View（如顶部的标题 TextView）
            if (child.javaClass.name != "com.xtc.setting.view.Preference") continue
            val summaryTv = child.findViewById<TextView>(tvSummaryId) ?: continue
            if (summaryTv.text.isNullOrEmpty()) continue
            addCopySupport(activity, child)
        }

        // 刷新 AppScrollView 的动画列表，使新加条目也有滚动缩放效果
        try {
            val scrollView = parent.parent
            val childCount = parent.childCount
            val children = (0 until childCount).map { parent.getChildAt(it) }
            XposedHelpers.callMethod(scrollView, "setAnimScaleViews", children)
        } catch (e: Throwable) {
            Log.w(TAG, "refresh animScaleViews failed: ${e.message}")
        }
    }

    // =============================================================
    // 工具方法
    // =============================================================

    private fun createPreference(cl: ClassLoader, context: android.content.Context, title: String, summary: String): View {
        val prefCls = XposedHelpers.findClass("com.xtc.setting.view.Preference", cl)
        val pref = XposedHelpers.newInstance(prefCls, context, null) as View
        XposedHelpers.callMethod(pref, "setTitle", title)
        XposedHelpers.callMethod(pref, "setSummary", summary)
        return pref
    }

    private fun updatePrefSummary(pref: View, summary: String) {
        XposedHelpers.callMethod(pref, "setSummary", summary)
    }

    private fun addCopySupport(activity: Activity, pref: View) {
        pref.setOnLongClickListener {
            try {
                val tvSummary = pref.findViewById<TextView>(
                    activity.resources.getIdentifier("tv_summary", "id", activity.packageName)
                )
                val summary = tvSummary?.text?.toString() ?: return@setOnLongClickListener false
                val clipboard = activity.getSystemService(android.content.Context.CLIPBOARD_SERVICE) as ClipboardManager
                clipboard.setPrimaryClip(ClipData.newPlainText("label", summary))
                Toast.makeText(activity, "Copied!", Toast.LENGTH_SHORT).show()
                true
            } catch (e: Throwable) {
                Log.w(TAG, "copy failed: ${e.message}")
                false
            }
        }
    }

    private fun readKernelVersion(): String {
        return try {
            java.io.BufferedReader(java.io.FileReader("/proc/version")).use { it.readLine() }
        } catch (e: Throwable) {
            Log.w(TAG, "readKernelVersion failed: ${e.message}")
            ""
        }
    }

    private fun getSystemProp(key: String, default: String = ""): String {
        return try {
            val spClass = Class.forName("android.os.SystemProperties")
            val getMethod = spClass.getDeclaredMethod("get", String::class.java, String::class.java)
            getMethod.invoke(null, key, default) as String
        } catch (e: Throwable) {
            Log.w(TAG, "getSystemProp('$key') failed: ${e.message}")
            default
        }
    }
}
