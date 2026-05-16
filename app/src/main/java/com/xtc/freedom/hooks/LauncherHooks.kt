package com.xtc.freedom.hooks

import android.content.Context
import android.util.Log
import com.xtc.freedom.pref.HookConfig
import de.robv.android.xposed.XC_MethodHook
import java.lang.reflect.Array
import java.util.HashMap

/**
 * com.xtc.i3launcher 进程所有 hook
 *
 * 目标: 大数据上报 / 日志采集 / 上课禁用 / 睡眠禁用 /
 *       官方禁用 / 防沉迷 / ModeManager / WhiteList
 *
 * 注意: 所有回调都必须在 beforeHookedMethod 开头检查 isHookEnabled，
 *       确保设置页开关能实时生效。禁止使用 hookAllMethodsSafe —
 *       改用 hookMethodSafe 指定参数类型，避免误 hook 继承链上的其他方法。
 */
object LauncherHooks {

    private const val TAG = "XtcFreedom[Launcher]"
    private const val PKG_BEHAVIOR = "com.xtc.common.bigdata"
    private const val PKG_LOG = "com.xtc.initservice.serve.impl"
    private const val PKG_MODE = "com.xtc.initservice.other.mode"
    private const val PKG_ANTI = "com.xtc.ultraframework.antiaddiction"

    fun apply(classLoader: ClassLoader?) {
        if (classLoader == null) {
            Log.w(TAG, "No classLoader, skipping launcher hooks")
            return
        }

        hookBehaviorUpload(classLoader)
        hookLogCollect(classLoader)
        hookClassMode(classLoader)
        hookSleepMode(classLoader)
        hookOfficialDisable(classLoader)
        hookAppDisable(classLoader)
        hookAntiAddiction(classLoader)
        hookModeManager(classLoader)
        hookWhiteList(classLoader)
        hookForceUpdate(classLoader)

        Log.i(TAG, "All launcher hooks installed")
    }

    // =============================================================
    // 1. 大数据上报 — BehaviorUtil 特定重载 (emmc / 行为数据 / flash)
    //    双保险: hookMethodSafe(按名) + hookBySignature(按签名), 防止单一故障
    // =============================================================
    private fun hookBehaviorUpload(cl: ClassLoader) {
        val behaviorCls = XtcHookBase.findClassSafe(cl, "$PKG_BEHAVIOR.BehaviorUtil") ?: return

        val cb1 = object : XC_MethodHook() {
            override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                if (!HookConfig.isHookEnabled(HookConfig.KEY_LAUNCHER_BEHAVIOR)) return
                logBypass("BehaviorUtil.${param.method.name}(Context, String, HashMap) blocked")
                param.result = null
            }
        }
        val cb2 = object : XC_MethodHook() {
            override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                if (!HookConfig.isHookEnabled(HookConfig.KEY_LAUNCHER_BEHAVIOR)) return
                logBypass("BehaviorUtil.${param.method.name}(Context, String, String, String, HashMap) blocked")
                param.result = null
            }
        }

        // 重载1: (Context, String, HashMap) -> void — m2834a
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_LAUNCHER_BEHAVIOR, behaviorCls, "a",
            Context::class.java, String::class.java, HashMap::class.java,
            callback = cb1
        )
        XtcHookBase.hookBySignature(
            HookConfig.KEY_LAUNCHER_BEHAVIOR, behaviorCls,
            Void.TYPE,
            arrayOf(Context::class.java, String::class.java, HashMap::class.java),
            callback = cb1
        )

        // 重载2: (Context, String, String, String, HashMap) -> void — m2832a
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_LAUNCHER_BEHAVIOR, behaviorCls, "a",
            Context::class.java, String::class.java, String::class.java, String::class.java, HashMap::class.java,
            callback = cb2
        )
        XtcHookBase.hookBySignature(
            HookConfig.KEY_LAUNCHER_BEHAVIOR, behaviorCls,
            Void.TYPE,
            arrayOf(Context::class.java, String::class.java, String::class.java, String::class.java, HashMap::class.java),
            callback = cb2
        )
    }

    // =============================================================
    // 2. 日志采集 — LogCollectServiceImpl
    // =============================================================
    private fun hookLogCollect(cl: ClassLoader) {
        val logCls = XtcHookBase.findClassSafe(cl, "$PKG_LOG.LogCollectServiceImpl") ?: return

        // uploadFile(String) — 上传日志文件
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_LOG_COLLECT, logCls, "uploadFile",
            String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_LOG_COLLECT)) return
                    logBypass("uploadFile blocked")
                    param.result = null
                }
            }
        )

        // startQiniuUpload(String, File) — 七牛云上传
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_LOG_COLLECT, logCls, "startQiniuUpload",
            String::class.java, java.io.File::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_LOG_COLLECT)) return
                    logBypass("startQiniuUpload blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 3. 上课禁用 — ClassModeServiceImpl + Presenter
    //    全部使用 hookMethodSafe (指定参数类型), 不 hook 继承方法
    // =============================================================
    private fun hookClassMode(cl: ClassLoader) {
        val implCls = XtcHookBase.findClassSafe(
            cl, "$PKG_MODE.service.classmode.ClassModeServiceImpl"
        ) ?: return
        val presenterCls = XtcHookBase.findClassSafe(
            cl, "$PKG_MODE.service.classmode.ClassModeServicePresenter"
        ) ?: return

        // Service — 用 hookMethodSafe(0参/1参) 代替 hookAllMethodsSafe
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_CLASS_MODE, implCls, "checkMode",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_CLASS_MODE)) return
                    logBypass("ClassModeService.checkMode() → false")
                    param.result = false
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_CLASS_MODE, implCls, "onResumeTop",
            Boolean::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_CLASS_MODE)) return
                    logBypass("ClassModeService.onResumeTop blocked")
                    param.result = null
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_CLASS_MODE, implCls, "onStopTop",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_CLASS_MODE)) return
                    logBypass("ClassModeService.onStopTop blocked")
                    param.result = null
                }
            }
        )

        // Presenter
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_CLASS_MODE, presenterCls, "handleTopRun",
            Boolean::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_CLASS_MODE)) return
                    logBypass("ClassModePresenter.handleTopRun blocked")
                    param.result = null
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_CLASS_MODE, presenterCls, "checkModeRunCondition",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_CLASS_MODE)) return
                    logBypass("ClassModePresenter.checkModeRunCondition() → false")
                    param.result = false
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_CLASS_MODE, presenterCls, "updateClassMode",
            List::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_CLASS_MODE)) return
                    logBypass("ClassModePresenter.updateClassMode blocked")
                    param.result = null
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_CLASS_MODE, presenterCls, "syncClassMode",
            String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_CLASS_MODE)) return
                    logBypass("ClassModePresenter.syncClassMode blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 4. 睡眠禁用 — SleepModeServiceImpl + Presenter
    // =============================================================
    private fun hookSleepMode(cl: ClassLoader) {
        val implCls = XtcHookBase.findClassSafe(
            cl, "$PKG_MODE.service.sleep.SleepModeServiceImpl"
        ) ?: return
        val presenterCls = XtcHookBase.findClassSafe(
            cl, "$PKG_MODE.service.sleep.SleepModeServicePresenter"
        ) ?: return

        // Service
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_SLEEP_MODE, implCls, "checkMode",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_SLEEP_MODE)) return
                    logBypass("SleepModeService.checkMode() → false")
                    param.result = false
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_SLEEP_MODE, implCls, "onResumeTop",
            Boolean::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_SLEEP_MODE)) return
                    logBypass("SleepModeService.onResumeTop blocked")
                    param.result = null
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_SLEEP_MODE, implCls, "onStopTop",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_SLEEP_MODE)) return
                    logBypass("SleepModeService.onStopTop blocked")
                    param.result = null
                }
            }
        )

        // Presenter
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_SLEEP_MODE, presenterCls, "handleTopRun",
            Boolean::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_SLEEP_MODE)) return
                    logBypass("SleepModePresenter.handleTopRun blocked")
                    param.result = null
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_SLEEP_MODE, presenterCls, "checkModeRunCondition",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_SLEEP_MODE)) return
                    logBypass("SleepModePresenter.checkModeRunCondition() → false")
                    param.result = false
                }
            }
        )
        // 修复: 原来是 updateClassMode — 实际方法名是 updateSleepMode
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_SLEEP_MODE, presenterCls, "updateSleepMode",
            List::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_SLEEP_MODE)) return
                    logBypass("SleepModePresenter.updateSleepMode blocked")
                    param.result = null
                }
            }
        )
        // 修复: 原来是 syncClassMode — 实际方法名是 syncSleepMode
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_SLEEP_MODE, presenterCls, "syncSleepMode",
            String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_SLEEP_MODE)) return
                    logBypass("SleepModePresenter.syncSleepMode blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 5. 应用禁用（官方禁用）— OfficialDisableServiceImpl + Presenter
    //    桌面侧实现: onResumeTop→handleRun(true) 启用禁用,
    //              onStopTop→handleRun(false) 解除禁用
    // =============================================================
    private fun hookOfficialDisable(cl: ClassLoader) {
        val implCls = XtcHookBase.findClassSafe(
            cl, "$PKG_MODE.service.official_disable.OfficialDisableServiceImpl"
        ) ?: return
        val presenterCls = XtcHookBase.findClassSafe(
            cl, "$PKG_MODE.service.official_disable.OfficialDisableModePresenter"
        ) ?: return

        // --- Service 层 ---

        // checkMode() → 返回 true 表示满足禁用条件, 桌面据此隐藏应用
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_OFFICIAL_DISABLE, implCls, "checkMode",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_OFFICIAL_DISABLE)) return
                    logBypass("OfficialDisableService.checkMode() → false")
                    param.result = false
                }
            }
        )

        // onResumeTop(boolean) → 启用禁用模式, 内部调用 presenter.handleRun(true)
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_OFFICIAL_DISABLE, implCls, "onResumeTop",
            Boolean::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_OFFICIAL_DISABLE)) return
                    logBypass("OfficialDisableService.onResumeTop blocked")
                    param.result = null
                }
            }
        )

        // onStopTop() → 解除禁用模式, 内部调用 presenter.handleRun(false)
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_OFFICIAL_DISABLE, implCls, "onStopTop",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_OFFICIAL_DISABLE)) return
                    logBypass("OfficialDisableService.onStopTop blocked")
                    param.result = null
                }
            }
        )

        // --- Presenter 层 ---

        // checkModeRunCondition() → 复杂的条件检查 (位置/时间/节假日/开关...)
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_OFFICIAL_DISABLE, presenterCls, "checkModeRunCondition",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_OFFICIAL_DISABLE)) return
                    logBypass("OfficialDisablePresenter.checkModeRunCondition() → false")
                    param.result = false
                }
            }
        )

        // handleRun(boolean) → 实际执行/停止禁用 (发送广播, 更新白名单等)
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_OFFICIAL_DISABLE, presenterCls, "handleRun",
            Boolean::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_OFFICIAL_DISABLE)) return
                    logBypass("OfficialDisablePresenter.handleRun blocked")
                    param.result = null
                }
            }
        )

        // isWhiteAppOpened() → 白名单是否开启, 返回 false 则所有应用被禁用
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_OFFICIAL_DISABLE, presenterCls, "isWhiteAppOpened",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_OFFICIAL_DISABLE)) return
                    logBypass("OfficialDisablePresenter.isWhiteAppOpened() → true")
                    param.result = true
                }
            }
        )

        // getWhiteAppList() → 返回白名单应用列表 (空数组 = 无白名单)
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_OFFICIAL_DISABLE, presenterCls, "getWhiteAppList",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_OFFICIAL_DISABLE)) return
                    logBypass("OfficialDisablePresenter.getWhiteAppList() → empty")
                    param.result = arrayOfNulls<String>(0)
                }
            }
        )

        // setInSchool(boolean) → 设置是否在校, 触发 checkMode
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_OFFICIAL_DISABLE, presenterCls, "setInSchool",
            Boolean::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_OFFICIAL_DISABLE)) return
                    logBypass("OfficialDisablePresenter.setInSchool blocked")
                    param.result = null
                }
            }
        )

        // dealSchoolLocation(int) → 处理到校/离校定位回调, 触发 checkMode
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_OFFICIAL_DISABLE, presenterCls, "dealSchoolLocation",
            Int::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_OFFICIAL_DISABLE)) return
                    logBypass("OfficialDisablePresenter.dealSchoolLocation blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 6. 云控应用下架 — RestrictAppsServiceImpl (eag) + Checker (eaf)
    //    双保险: hookMethodSafe(按名) + hookBySignature(按签名)
    //    签名: (String) -> boolean
    // =============================================================
    private fun hookAppDisable(cl: ClassLoader) {
        val restrictCls = XtcHookBase.findClassSafe(
            cl, "kotlinx.coroutines.sync.eag"
        )
        val checkerCls = XtcHookBase.findClassSafe(
            cl, "kotlinx.coroutines.sync.eaf"
        )

        // eag — 核心: 判断应用是否被云控下架
        if (restrictCls != null) {
            val cb = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_LAUNCHER_APP_DISABLE)) return
                    val pkg = param.args[0] as String
                    logBypass("RestrictApps.${param.method.name}($pkg) → false")
                    param.result = false
                }
            }
            XtcHookBase.hookMethodSafe(
                HookConfig.KEY_LAUNCHER_APP_DISABLE, restrictCls, "mo20818a",
                String::class.java, callback = cb
            )
            XtcHookBase.hookBySignature(
                HookConfig.KEY_LAUNCHER_APP_DISABLE, restrictCls,
                java.lang.Boolean.TYPE,
                arrayOf(String::class.java), callback = cb
            )
        }

        // eaf — 辅助检查器
        if (checkerCls != null) {
            val cb = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_LAUNCHER_APP_DISABLE)) return
                    val pkg = param.args[0] as String
                    logBypass("RestrictAppsChecker.${param.method.name}($pkg) → false")
                    param.result = false
                }
            }
            XtcHookBase.hookMethodSafe(
                HookConfig.KEY_LAUNCHER_APP_DISABLE, checkerCls, "mo12714a",
                String::class.java, callback = cb
            )
            XtcHookBase.hookBySignature(
                HookConfig.KEY_LAUNCHER_APP_DISABLE, checkerCls,
                java.lang.Boolean.TYPE,
                arrayOf(String::class.java), callback = cb
            )
        }
    }

    // =============================================================
    // 7. 防沉迷（Launcher侧）— AntiAddictionManager / ImplV27
    //    注意: Manager 的方法名是 registerAddictionCallback 而非 register
    // =============================================================
    private fun hookAntiAddiction(cl: ClassLoader) {
        val mgrCls = XtcHookBase.findClassSafe(
            cl, "$PKG_ANTI.AntiAddictionManager"
        ) ?: return
        val implCls = XtcHookBase.findClassSafe(
            cl, "$PKG_ANTI.AntiAddictionImplV27"
        ) ?: return

        val cbCls = XtcHookBase.findClassSafe(
            cl, "com.xtc.ultraframework.app.IAntiActivityManager\$AddictionCallback"
        ) ?: return

        // Manager
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_LAUNCHER_ANTI, mgrCls, "registerAddictionCallback",
            cbCls,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_LAUNCHER_ANTI)) return
                    logBypass("AntiAddictionManager.registerAddictionCallback blocked")
                    param.result = null
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_LAUNCHER_ANTI, mgrCls, "unregisterAddictionCallback",
            cbCls,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_LAUNCHER_ANTI)) return
                    logBypass("AntiAddictionManager.unregisterAddictionCallback blocked")
                    param.result = null
                }
            }
        )

        // ImplV27 — 参数类型: IAntiActivityManager.AddictionCallback
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_LAUNCHER_ANTI, implCls, "registerAddictionCallback",
            cbCls,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_LAUNCHER_ANTI)) return
                    logBypass("AntiAddictionImplV27.registerAddictionCallback blocked")
                    param.result = null
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_LAUNCHER_ANTI, implCls, "unregisterAddictionCallback",
            cbCls,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_LAUNCHER_ANTI)) return
                    logBypass("AntiAddictionImplV27.unregisterAddictionCallback blocked")
                    param.result = null
                }
            }
        )
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_LAUNCHER_ANTI, implCls, "statisticalAudioDuration",
            Int::class.javaPrimitiveType, Int::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_LAUNCHER_ANTI)) return
                    logBypass("AntiAddictionImplV27.statisticalAudioDuration blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 8. ModeManager — 全局模式检查
    // =============================================================
    private fun hookModeManager(cl: ClassLoader) {
        val mmCls = XtcHookBase.findClassSafe(
            cl, "$PKG_MODE.ModeManager"
        ) ?: return
        val modeCls = XtcHookBase.findClassSafe(
            cl, "$PKG_MODE.module.Mode"
        ) ?: return

        // checkMode(int, Mode...) — varargs 编译为 Mode[]
        val modeArrayCls = Array.newInstance(modeCls, 0).javaClass
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_CLASS_MODE, mmCls, "checkMode",
            Int::class.javaPrimitiveType, modeArrayCls,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_CLASS_MODE)) return
                    logBypass("ModeManager.checkMode blocked")
                    param.result = null
                }
            }
        )

        // resetModeIfRunning(int, Mode)
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_CLASS_MODE, mmCls, "resetModeIfRunning",
            Int::class.javaPrimitiveType, modeCls,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_CLASS_MODE)) return
                    logBypass("ModeManager.resetModeIfRunning blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 9. BaseModeServicePresenter — 白名单更新
    //    路径注意: service.base.BaseModeServicePresenter (有 base 子包)
    // =============================================================
    private fun hookWhiteList(cl: ClassLoader) {
        val baseCls = XtcHookBase.findClassSafe(
            cl, "$PKG_MODE.service.base.BaseModeServicePresenter"
        ) ?: return
        val modeCls = XtcHookBase.findClassSafe(
            cl, "$PKG_MODE.module.Mode"
        ) ?: return

        // updateModeWhiteList(Context, Mode, boolean)
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_CLASS_MODE, baseCls, "updateModeWhiteList",
            Context::class.java, modeCls, Boolean::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    if (!HookConfig.isHookEnabled(HookConfig.KEY_CLASS_MODE)) return
                    logBypass("BaseModeServicePresenter.updateModeWhiteList blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 10. 强制版本上报 — AppVersionServeImpl
    //     initAppVersion(needCover, forceUpdate) — 双保险
    //     签名: (boolean, boolean) -> void
    // =============================================================
    private fun hookForceUpdate(cl: ClassLoader) {
        val cls = XtcHookBase.findClassSafe(
            cl, "com.xtc.initservice.serve.impl.AppVersionServeImpl"
        ) ?: return

        val cb = object : XC_MethodHook() {
            override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                if (!HookConfig.isHookEnabled(HookConfig.KEY_FORCE_UPDATE)) return
                val forceUpdate = param.args[1] as Boolean
                if (forceUpdate) {
                    logBypass("AppVersionServeImpl.${param.method.name}(forceUpdate=true) blocked")
                    param.result = null
                }
            }
        }
        XtcHookBase.hookMethodSafe(
            HookConfig.KEY_FORCE_UPDATE, cls, "initAppVersion",
            Boolean::class.javaPrimitiveType, Boolean::class.javaPrimitiveType,
            callback = cb
        )
        XtcHookBase.hookBySignature(
            HookConfig.KEY_FORCE_UPDATE, cls,
            Void.TYPE,
            arrayOf(Boolean::class.javaPrimitiveType!!, Boolean::class.javaPrimitiveType!!),
            callback = cb
        )
    }

    // =============================================================
    // 工具
    // =============================================================
    private fun logBypass(msg: String) {
        Log.e(TAG, "[BYPASS] $msg")
    }
}
