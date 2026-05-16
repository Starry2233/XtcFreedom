package com.xtc.moment.plus

import android.util.Log
import de.robv.android.xposed.IXposedHookLoadPackage
import de.robv.android.xposed.callbacks.XC_LoadPackage

/**
 * MomentPlus Xposed 模块入口
 *
 * 目标: com.xtc.i3launcher — 拦截 Moment (时刻/朋友圈) 发布内容
 */
class XposedEntry : IXposedHookLoadPackage {

    override fun handleLoadPackage(lpparam: XC_LoadPackage.LoadPackageParam) {
        if (lpparam.packageName != TARGET_PACKAGE) return

        Log.i(TAG, "i3launcher detected, applying Moment hooks...")
        MomentHooks.apply(lpparam.classLoader)
    }

    companion object {
        private const val TAG = "MomentPlus"
        private const val TARGET_PACKAGE = "com.xtc.i3launcher"
    }
}
