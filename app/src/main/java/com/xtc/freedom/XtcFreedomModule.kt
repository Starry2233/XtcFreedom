package com.xtc.freedom

import android.util.Log
import com.xtc.freedom.hooks.LauncherHooks
import com.xtc.freedom.hooks.SettingHooks
import com.xtc.freedom.hooks.SystemServerHooks
import com.xtc.freedom.pref.HookConfig
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.callbacks.XC_LoadPackage

/**
 * XtcFreedom Xposed 模块入口
 *
 * 目标:
 *   - system_server → Root检测 / 云控 / 防沉迷 / 应用禁用等
 *   - com.xtc.launcher → 上课禁用 / 睡眠禁用 / 大数据上报等
 */
class XtcFreedomModule : IXposedHookLoadPackage {

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        // 所有进程都打日志，确认模块被加载
        if (lpparam.packageName in listOf(PROCESS_SYSTEM_SERVER, PROCESS_LAUNCHER, PROCESS_SETTING)) {
            Log.e(TAG, "handleLoadPackage: ${lpparam.packageName}")
        }

        // 初始化配置 (XSharedPreferences)
        try {
            HookConfig.initForXposed()
        } catch (e: Throwable) {
            Log.w(TAG, "HookConfig init warning: ${e.message}")
        }

        when (lpparam.packageName) {
            PROCESS_SYSTEM_SERVER -> {
                Log.i(TAG, "system_server detected, applying hooks...")
                SystemServerHooks.apply(lpparam.classLoader)
            }
            PROCESS_LAUNCHER -> {
                Log.i(TAG, "XTC Launcher detected, applying hooks...")
                try {
                    LauncherHooks.apply(lpparam.classLoader)
                } catch (e: Throwable) {
                    Log.e(TAG, "LauncherHooks failed: ${e.message}")
                }
            }
            PROCESS_SETTING -> {
                Log.i(TAG, "XTC Setting detected, applying hooks...")
                try {
                    SettingHooks.apply(lpparam.classLoader)
                } catch (e: Throwable) {
                    Log.e(TAG, "SettingHooks failed: ${e.message}")
                }
            }
        }
    }

    companion object {
        private const val TAG = "XtcFreedom"
        private const val PROCESS_SYSTEM_SERVER = "android"
        private const val PROCESS_LAUNCHER = "com.xtc.i3launcher"
        private const val PROCESS_SETTING = "com.xtc.setting"
    }
}
