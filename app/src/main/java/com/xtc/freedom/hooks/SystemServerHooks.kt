package com.xtc.freedom.hooks

import android.os.Process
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

    /** 墓碑模式: 已冻结的 PID 集合 */
    private val frozenPids = java.util.Collections.synchronizedSet(mutableSetOf<Int>())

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
        hookRamPolicy(classLoader)
        hookSetOomAdj(classLoader)
        hookProcessKill(classLoader)
        hookActivityResume(classLoader)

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
    // 12. RAM 策略控制 (禁用杀后台 / 墓碑模式)
    // =============================================================
    private fun hookRamPolicy(cl: ClassLoader) {
        val ramCls = XtcHookBase.findClassSafe(
            cl, "com.android.server.performance.policy.ram.RamPolicyExecutor"
        ) ?: return

        // checkMemoryStatus — 模式1: 完全阻止; 模式2: 放行(killOneProcess/hook截获)
        try {
            XposedBridge.hookAllMethods(ramCls, "checkMemoryStatus", object : XC_MethodHook() {
                override fun beforeHookedMethod(param: MethodHookParam) {
                    when (getRamPolicy()) {
                        1 -> {
                            logBypass("checkMemoryStatus blocked (禁用后台管控)")
                            param.result = null
                        }
                    }
                }
            })
        } catch (_: Throwable) {}

        // doLRUReclaim — 模式1: 阻止; 模式2: freeze
        try {
            XposedBridge.hookAllMethods(ramCls, "doLRUReclaim", object : XC_MethodHook() {
                override fun beforeHookedMethod(param: MethodHookParam) {
                    when (getRamPolicy()) {
                        1 -> {
                            logBypass("doLRUReclaim blocked (禁用后台管控)")
                            param.result = null
                        }
                        2 -> {
                            logBypass("doLRUReclaim → freezing targets (墓碑模式)")
                            param.result = null
                            val idleMs = param.args[0] as? Long ?: return@beforeHookedMethod
                            val isLowRam = param.args[1] as? Boolean ?: return@beforeHookedMethod
                            freezeLRUTargets(param.thisObject, idleMs, isLowRam)
                        }
                    }
                }
            })
        } catch (_: Throwable) {}

        // killOneProcess — 模式2: SIGSTOP 代替 kill
        try {
            XposedBridge.hookAllMethods(ramCls, "killOneProcess", object : XC_MethodHook() {
                override fun beforeHookedMethod(param: MethodHookParam) {
                    if (getRamPolicy() != 2) return
                    val pid = param.args[0] as? Int ?: return
                    logBypass("killOneProcess($pid) → SIGSTOP (墓碑模式)")
                    Process.sendSignal(pid, 19)
                    frozenPids.add(pid)
                    param.result = null
                }
            })
        } catch (_: Throwable) {}

        Log.i(TAG, "RAM policy hooks installed (mode=${getRamPolicy()})")
    }

    // =============================================================
    // 墓碑模式: 冻结 LRU 回收目标
    // =============================================================
    private fun freezeLRUTargets(executor: Any, idleThresholdMs: Long, isLowRam: Boolean) {
        try {
            @Suppress("UNCHECKED_CAST")
            val targets = XposedHelpers.callMethod(
                executor, "getLeastRecentUsedPkg", idleThresholdMs, isLowRam
            ) as? List<*> ?: return

            if (targets.isEmpty()) return

            val am = XposedHelpers.getObjectField(executor, "mAm") as? android.app.ActivityManager ?: return
            val procs = am.runningAppProcesses ?: return

            for (target in targets) {
                if (target == null) continue
                val pkgName = XposedHelpers.getObjectField(target, "pkgName") as? String ?: continue
                val uid = XposedHelpers.getIntField(target, "uid")
                for (proc in procs) {
                    val pkgList = proc.pkgList ?: continue
                    if (proc.uid == uid || pkgList.contains(pkgName)) {
                        if (frozenPids.add(proc.pid)) {
                            logBypass("Freezing $pkgName pid=${proc.pid}")
                            Process.sendSignal(proc.pid, 19)
                        }
                    }
                }
            }
        } catch (e: Throwable) {
            Log.w(TAG, "freezeLRUTargets error: ${e.message}")
        }
    }

    // =============================================================
    // 墓碑模式: Activity 恢复时解冻
    // =============================================================
    private fun hookActivityResume(cl: ClassLoader) {
        val stackCls = XtcHookBase.findClassSafe(cl, "com.android.server.am.ActivityStack") ?: return
        try {
            XposedBridge.hookAllMethods(
                stackCls, "resumeTopActivityInnerLocked",
                object : XC_MethodHook() {
                    override fun beforeHookedMethod(param: MethodHookParam) {
                        if (frozenPids.isEmpty()) return
                        if (getRamPolicy() != 2) return
                        try {
                            val topActivity = XposedHelpers.callMethod(
                                param.thisObject, "topRunningActivityLocked", true
                            ) ?: return
                            val app = XposedHelpers.getObjectField(topActivity, "app") ?: return
                            val pid = XposedHelpers.getIntField(app, "pid")
                            if (frozenPids.remove(pid)) {
                                logBypass("Unfreeze pid=$pid (activity resume)")
                                Process.sendSignal(pid, 18) // SIGCONT
                            }
                        } catch (_: Throwable) {}
                    }
                }
            )
        } catch (_: Throwable) {}
    }

    // =============================================================
    // 13. LMK/AMS 杀后台拦截 (兼容模式1/模式2)
    // =============================================================
    private fun hookSetOomAdj(cl: ClassLoader) {
        // 拦截 ProcessList.setOomAdj — LMK 通过此方法获取进程 adj
        // 仅模式1(禁用杀后台): 缓存进程 adj → 100 (VISIBLE), LMK 不杀
        // 模式2(墓碑): 保持 adj 900+ 不变, 让系统正常回收, 我们在 hookProcessKill 转 SIGSTOP
        val plCls = XtcHookBase.findClassSafe(cl, "com.android.server.am.ProcessList") ?: return
        try {
            XposedBridge.hookAllMethods(plCls, "setOomAdj", object : XC_MethodHook() {
                override fun beforeHookedMethod(param: MethodHookParam) {
                    if (getRamPolicy() != 1) return // 仅模式1
                    val adj = param.args[2] as? Int ?: return
                    if (adj < 900) return
                    param.args[2] = 100 // VISIBLE_APP_ADJ
                }
            })
            Log.i(TAG, "ProcessList.setOomAdj hook installed")
        } catch (e: Throwable) {
            Log.w(TAG, "hookSetOomAdj failed: ${e.message}")
        }
    }

    private fun hookProcessKill(cl: ClassLoader) {
        // 拦截 ProcessRecord.kill — AMS 直接杀缓存进程
        // 模式1: 阻止杀
        // 模式2: SIGSTOP 代替杀
        val prCls = XtcHookBase.findClassSafe(cl, "com.android.server.am.ProcessRecord") ?: return
        try {
            XposedBridge.hookAllMethods(prCls, "kill", object : XC_MethodHook() {
                override fun beforeHookedMethod(param: MethodHookParam) {
                    val policy = getRamPolicy()
                    if (policy == 0) return
                    val proc = param.thisObject ?: return
                    try {
                        val setAdj = XposedHelpers.getIntField(proc, "setAdj")
                        if (setAdj < 900) return // 非缓存进程不拦截
                        val pid = XposedHelpers.getIntField(proc, "pid")
                        when (policy) {
                            1 -> {
                                logBypass("AMS kill blocked for pid=$pid (adj=$setAdj)")
                                // 标记 killedByAm 防 AMS 重试
                                XposedHelpers.setBooleanField(proc, "killedByAm", true)
                                XposedHelpers.setBooleanField(proc, "killed", true)
                                param.result = null
                            }
                            2 -> {
                                logBypass("AMS kill pid=$pid → SIGSTOP (墓碑模式)")
                                Process.sendSignal(pid, 19)
                                frozenPids.add(pid)
                                // 标记 killedByAm 防 AMS 下次循环再调 kill()
                                XposedHelpers.setBooleanField(proc, "killedByAm", true)
                                XposedHelpers.setBooleanField(proc, "killed", true)
                                param.result = null
                            }
                        }
                    } catch (_: Throwable) {}
                }
            })
            Log.i(TAG, "ProcessRecord.kill hook installed")
        } catch (e: Throwable) {
            Log.w(TAG, "hookProcessKill failed: ${e.message}")
        }
    }

    // =============================================================
    // 工具
    // =============================================================
    private fun logBypass(msg: String) {
        Log.i(TAG, "[BYPASS] $msg")
    }

    /** 运行时读取 RAM 策略模式 */
    private fun getRamPolicy(): Int {
        return try {
            com.xtc.freedom.pref.HookConfig.getRamPolicyXposed()
        } catch (_: Throwable) { 0 }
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
