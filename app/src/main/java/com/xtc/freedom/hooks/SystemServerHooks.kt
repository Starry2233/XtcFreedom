package com.xtc.freedom.hooks

import android.util.Log
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers

/**
 * system_server 进程所有 hook
 *
 * 目标: Root检测 / 云控 / Bootloader重启 / 远程卸载 / 分区校验 /
 *       防沉迷 / 应用禁用 / 断网 / ModuleSwitch / 行为数据上报
 */
object SystemServerHooks {

    private const val TAG = "XtcFreedom[SS]"
    private const val PKG_XGSE = "com.android.server.xgseserver.xss"
    private const val PKG_ADDICTION = "com.android.server.addiction"
    private const val PKG_BEHAVIOR = "com.android.server.xtcbehavior"

    fun apply(classLoader: ClassLoader?) {
        if (classLoader == null) {
            Log.w(TAG, "No classLoader, skipping system_server hooks")
            return
        }

        hookRootDetection(classLoader)
        hookBootReboot(classLoader)
        hookCloudControl(classLoader)
        hookRemoteUninstall(classLoader)
        hookSeException(classLoader)
        hookAntiAddiction(classLoader)
        hookAppDisable(classLoader)
        hookNetworkBlock(classLoader)
        hookModuleSwitch(classLoader)
        hookBehaviorUpload(classLoader)
        hookOverlayAndDialog(classLoader)

        Log.i(TAG, "All system_server hooks installed")
    }

    // =============================================================
    // 1. Root 检测
    // =============================================================
    private fun hookRootDetection(cl: ClassLoader) {
        val xsesCls = XtcHookBase.findClassSafe(cl, "$PKG_XGSE.xsesService") ?: return

        // isDRed() → false
        XtcHookBase.hookMethodSafe(
            HookConfigRef.KEY_ROOT_DETECTION, xsesCls, "isDRed",
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("isDRed() → false")
                    param.result = false
                }
            }
        )

        // xsesCR() → false
        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_ROOT_DETECTION, xsesCls, "xsesCR",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("xsesCR() → false")
                    param.result = false
                }
            }
        )

        // checkRootMethod2() → false
        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_ROOT_DETECTION, xsesCls, "checkRootMethod2",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("checkRootMethod2() → false")
                    param.result = false
                }
            }
        )

        // phoneCS 字段注入
        try {
            XposedHelpers.setBooleanField(xsesCls, "phoneCS", false)
            Log.d(TAG, "phoneCS=0 injected")
        } catch (_: Throwable) {}
    }

    // =============================================================
    // 2. Bootloader 重启 (phase 550 → reboot "xsebootloader")
    // =============================================================
    private fun hookBootReboot(cl: ClassLoader) {
        val pmCls = XtcHookBase.findClassSafe(cl, "android.os.PowerManager") ?: return

        XtcHookBase.hookMethodSafe(
            HookConfigRef.KEY_BOOT_REBOOT, pmCls, "reboot",
            String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    val reason = param.args[0] as? String ?: ""
                    if (reason == "xsebootloader") {
                        logBypass("Bootloader reboot blocked! reason=$reason")
                        param.result = null
                    }
                }
            }
        )
    }

    // =============================================================
    // 3. 云控指令
    // =============================================================
    private fun hookCloudControl(cl: ClassLoader) {
        val xsesCls = XtcHookBase.findClassSafe(cl, "$PKG_XGSE.xsesService") ?: return

        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_CLOUD_CONTROL, xsesCls, "processServerPush",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    val msg = param.args.firstOrNull()?.toString() ?: "?"
                    logBypass("processServerPush blocked: $msg")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 4. 远程卸载
    // =============================================================
    private fun hookRemoteUninstall(cl: ClassLoader) {
        val semCls = XtcHookBase.findClassSafe(cl, "$PKG_XGSE.SystemExceptionManager") ?: return

        XtcHookBase.hookMethodSafe(
            HookConfigRef.KEY_REMOTE_UNINSTALL, semCls, "doUninstall",
            String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("doUninstall blocked: ${param.args[0]}")
                    param.result = null
                }
            }
        )

        // 也hook private uninstall方法
        try {
            XposedBridge.hookAllMethods(semCls, "uninstall", object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("uninstall blocked: ${param.args.firstOrNull()}")
                    param.result = null
                }
            })
        } catch (_: Throwable) {}
    }

    // =============================================================
    // 5. 分区校验异常上报
    // =============================================================
    private fun hookSeException(cl: ClassLoader) {
        val amCls = XtcHookBase.findClassSafe(cl, "android.app.ActivityManager") ?: return

        XtcHookBase.hookMethodSafe(
            HookConfigRef.KEY_SE_EXCEPTION, amCls, "logSeException",
            Boolean::class.javaPrimitiveType,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("logSeException blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 6. 防沉迷 (SystemServer 侧)
    // =============================================================
    private fun hookAntiAddiction(cl: ClassLoader) {
        val antiCls = XtcHookBase.findClassSafe(cl, "$PKG_ADDICTION.AntiAddictionManagerService") ?: return

        // notifyAppState — 应用状态跟踪
        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_ANTI_ADDICTION_SYS, antiCls, "notifyAppState",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    val pkg = param.args.getOrNull(1)?.toString() ?: "?"
                    val state = param.args.getOrNull(4)?.toString() ?: "?"
                    logBypass("notifyAppState blocked: $pkg -> $state")
                    param.result = null
                }
            }
        )

        // sendDataToApp — 使用时长上报
        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_ANTI_ADDICTION_SYS, antiCls, "sendDataToApp",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    val pkg = param.args.getOrNull(1)?.toString() ?: "?"
                    logBypass("sendDataToApp blocked: $pkg")
                    param.result = null
                }
            }
        )

        // registerAddictionCallback
        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_ANTI_ADDICTION_SYS, antiCls, "registerAddictionCallback",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("registerAddictionCallback blocked")
                    param.result = null
                }
            }
        )

        // unregisterAddictionCallback
        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_ANTI_ADDICTION_SYS, antiCls, "unregisterAddictionCallback",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("unregisterAddictionCallback blocked")
                    param.result = null
                }
            }
        )

        // statsMusicPlayTime
        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_ANTI_ADDICTION_SYS, antiCls, "statsMusicPlayTime",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("statsMusicPlayTime blocked")
                    param.result = null
                }
            }
        )

        // statisticalAudioDuration
        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_ANTI_ADDICTION_SYS, antiCls, "statisticalAudioDuration",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("statisticalAudioDuration blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 7. 应用禁用 (使用 beforeHookedMethod 阻止方法执行)
    // =============================================================
    private fun hookAppDisable(cl: ClassLoader) {
        val semCls = XtcHookBase.findClassSafe(cl, "$PKG_XGSE.SystemExceptionManager") ?: return

        XtcHookBase.hookMethodSafe(
            HookConfigRef.KEY_APP_DISABLE, semCls, "doDisableApp",
            String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("doDisableApp blocked: ${param.args[0]}")
                    param.result = null
                }
            }
        )

        try {
            XposedBridge.hookAllMethods(semCls, "disableApp", object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("disableApp blocked")
                    param.result = null
                }
            })
        } catch (_: Throwable) {}
    }

    // =============================================================
    // 8. 断网控制
    // =============================================================
    private fun hookNetworkBlock(cl: ClassLoader) {
        val semCls = XtcHookBase.findClassSafe(cl, "$PKG_XGSE.SystemExceptionManager") ?: return

        XtcHookBase.hookMethodSafe(
            HookConfigRef.KEY_NETWORK_BLOCK, semCls, "doDenyNetworkAccessApp",
            String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("doDenyNetworkAccessApp blocked: ${param.args[0]}")
                    param.result = null
                }
            }
        )

        XtcHookBase.hookMethodSafe(
            HookConfigRef.KEY_NETWORK_BLOCK, semCls, "denyNetworkAccessAddress",
            String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("denyNetworkAccessAddress blocked: ${param.args[0]}")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 9. ModuleSwitch 覆盖
    // =============================================================
    private fun hookModuleSwitch(cl: ClassLoader) {
        val xsesCls = XtcHookBase.findClassSafe(cl, "$PKG_XGSE.xsesService") ?: return

        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_MODULE_SWITCH, xsesCls, "updateModuleSwitch",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("updateModuleSwitch overridden — forcing all switches OFF")
                    try {
                        // 通过反射强制设置字段
                        val instance = param.thisObject
                        val fields = instance.javaClass.declaredFields
                        for (f in fields) {
                            if (f.name.contains("Switch") || f.name.contains("Policy")) {
                                f.isAccessible = true
                                if (f.type == Boolean::class.javaPrimitiveType ||
                                    f.type == java.lang.Boolean::class.java) {
                                    f.setBoolean(instance, false)
                                }
                            }
                        }
                    } catch (_: Throwable) {}
                }
            }
        )
    }

    // =============================================================
    // 10. 行为数据上报
    // =============================================================
    private fun hookBehaviorUpload(cl: ClassLoader) {
        val behaviorCls = XtcHookBase.findClassSafe(cl, "$PKG_BEHAVIOR.XtcBehaviorServiceImpl") ?: return

        XtcHookBase.hookAllMethodsSafe(
            HookConfigRef.KEY_BEHAVIOR_UPLOAD, behaviorCls, "sendData",
            object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("XtcBehavior.sendData blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 11. 弹窗/覆盖层 拦截
    // =============================================================
    private fun hookOverlayAndDialog(cl: ClassLoader) {
        val semCls = XtcHookBase.findClassSafe(cl, "$PKG_XGSE.SystemExceptionManager") ?: return

        XtcHookBase.hookMethodSafe(
            HookConfigRef.KEY_CLOUD_CONTROL, semCls, "showStrictModeOverlay",
            String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("showStrictModeOverlay blocked")
                    param.result = null
                }
            }
        )

        XtcHookBase.hookMethodSafe(
            HookConfigRef.KEY_CLOUD_CONTROL, semCls, "messageDialog",
            String::class.java,
            callback = object : XC_MethodHook() {
                override fun beforeHookedMethod(param: XC_MethodHook.MethodHookParam) {
                    logBypass("messageDialog blocked")
                    param.result = null
                }
            }
        )
    }

    // =============================================================
    // 工具
    // =============================================================
    private fun logBypass(msg: String) {
        Log.i(TAG, "[BYPASS] $msg")
    }

    /** 内部引用HookConfig常量，避免依赖注入 */
    private object HookConfigRef {
        const val KEY_ROOT_DETECTION = "hook_root_detection"
        const val KEY_BOOT_REBOOT = "hook_boot_reboot"
        const val KEY_CLOUD_CONTROL = "hook_cloud_control"
        const val KEY_REMOTE_UNINSTALL = "hook_remote_uninstall"
        const val KEY_SE_EXCEPTION = "hook_se_exception"
        const val KEY_ANTI_ADDICTION_SYS = "hook_anti_addiction_sys"
        const val KEY_APP_DISABLE = "hook_app_disable"
        const val KEY_NETWORK_BLOCK = "hook_network_block"
        const val KEY_MODULE_SWITCH = "hook_module_switch"
        const val KEY_BEHAVIOR_UPLOAD = "hook_behavior_upload"
    }
}
