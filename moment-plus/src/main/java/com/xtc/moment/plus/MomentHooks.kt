package com.xtc.moment.plus

import android.util.Log
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedHelpers

/**
 * Moment (朋友圈/时刻) 发布内容自定义 Hook
 *
 * 替换旧的 smali_patch + sdcard 文件读取方案，
 * 改用 SharedPreferences 配置覆盖发布内容。
 */
object MomentHooks {

    private const val TAG = "MomentPlus"

    fun apply(classLoader: ClassLoader?) {
        if (classLoader == null) {
            Log.w(TAG, "No classLoader, skipping")
            return
        }

        MomentConfig.initForXposed()

        hookShareImageMoment(classLoader)
        hookShareImagePublish(classLoader)
        hookShareTextPublish(classLoader)
        hookShareVideoMoment(classLoader)
        hookPublishMomentBody(classLoader)

        Log.i(TAG, "All moment hooks installed")
    }

    private fun hookShareImageMoment(cl: ClassLoader) {
        hookSetter(cl, "com.xtc.moment.module.bean.ShareImageMoment", "imagepublish")
    }

    private fun hookShareImagePublish(cl: ClassLoader) {
        hookSetter(cl, "com.xtc.moment.module.bean.ShareImagePublish", "imagepublish")
    }

    private fun hookShareTextPublish(cl: ClassLoader) {
        hookTextSetter(cl, "com.xtc.moment.module.bean.ShareTextPublish")
    }

    private fun hookShareVideoMoment(cl: ClassLoader) {
        hookSetter(cl, "com.xtc.moment.module.bean.ShareVideoMoment", "videomoment")
    }

    private fun hookSetter(cl: ClassLoader, className: String, type: String) {
        val beanCls = findClassSafe(cl, className) ?: return

        // setAppIcon
        hookMethodSafe(beanCls, "setAppIcon", ByteArray::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!MomentConfig.isEnabled()) return
                    if (MomentConfig.getIconMode() == MomentConfig.ICON_MODE_CLEAR) {
                        Log.i(TAG, "$className.setAppIcon → cleared")
                        param.args[0] = ByteArray(0)
                    }
                }
            }
        )

        // setAppName
        hookMethodSafe(beanCls, "setAppName", String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!MomentConfig.isEnabled()) return
                    val name = when (type) {
                        "imagepublish" -> MomentConfig.getImageAppName()
                        "videomoment" -> MomentConfig.getVideoAppName()
                        else -> ""
                    }
                    if (name.isNotEmpty()) {
                        Log.i(TAG, "$className.setAppName → $name")
                        param.args[0] = name
                    }
                }
            }
        )

        // setTextMsg
        hookMethodSafe(beanCls, "setTextMsg", String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!MomentConfig.isEnabled()) return
                    val content = when (type) {
                        "imagepublish" -> MomentConfig.getImageContent()
                        "videomoment" -> MomentConfig.getVideoContent()
                        else -> ""
                    }
                    if (content.isNotEmpty()) {
                        Log.i(TAG, "$className.setTextMsg → $content")
                        param.args[0] = content
                    }
                }
            }
        )
    }

    private fun hookTextSetter(cl: ClassLoader, className: String) {
        val beanCls = findClassSafe(cl, className) ?: return

        hookMethodSafe(beanCls, "setAppIcon", ByteArray::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!MomentConfig.isEnabled()) return
                    if (MomentConfig.getIconMode() == MomentConfig.ICON_MODE_CLEAR) {
                        Log.i(TAG, "$className.setAppIcon → cleared")
                        param.args[0] = ByteArray(0)
                    }
                }
            }
        )

        hookMethodSafe(beanCls, "setAppName", String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!MomentConfig.isEnabled()) return
                    val name = MomentConfig.getTextAppName()
                    if (name.isNotEmpty()) {
                        Log.i(TAG, "$className.setAppName → $name")
                        param.args[0] = name
                    }
                }
            }
        )

        hookMethodSafe(beanCls, "setContent", String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!MomentConfig.isEnabled()) return
                    val content = MomentConfig.getTextContent()
                    if (content.isNotEmpty()) {
                        Log.i(TAG, "$className.setContent → $content")
                        param.args[0] = content
                    }
                }
            }
        )
    }

    private fun hookPublishMomentBody(cl: ClassLoader) {
        val bodyCls = findClassSafe(cl, "com.xtc.moment.net.bean.PublishMomentBody") ?: return

        hookMethodSafe(bodyCls, "setLocation", String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!MomentConfig.isEnabled()) return
                    val loc = MomentConfig.getLocation()
                    if (loc.isNotEmpty()) {
                        Log.i(TAG, "PublishMomentBody.setLocation → $loc")
                        param.args[0] = loc
                    }
                }
            }
        )

        hookMethodSafe(bodyCls, "setLocationTag", String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!MomentConfig.isEnabled() || !MomentConfig.isClearLocationTag()) return
                    Log.i(TAG, "PublishMomentBody.setLocationTag → cleared")
                    param.args[0] = ""
                }
            }
        )
    }

    // ===== 安全工具 =====

    private fun findClassSafe(cl: ClassLoader?, className: String): Class<*>? {
        if (cl == null) return null
        return try {
            XposedHelpers.findClass(className, cl)
        } catch (e: Throwable) {
            Log.w(TAG, "Class not found: $className — ${e.message}")
            null
        }
    }

    private fun hookMethodSafe(
        clazz: Class<*>?, methodName: String,
        vararg paramTypes: Any?, callback: XC_MethodHook
    ) {
        if (clazz == null) return
        try {
            XposedHelpers.findAndHookMethod(clazz, methodName, *paramTypes, callback)
            Log.d(TAG, "Hooked: ${clazz.simpleName}.$methodName")
        } catch (e: Throwable) {
            Log.w(TAG, "Hook failed (${clazz.simpleName}.$methodName): ${e.message}")
        }
    }
}
