package com.xtc.freedom.hooks

import android.util.Log
import com.xtc.freedom.pref.HookConfig
import de.robv.android.xposed.XC_MethodHook
import de.robv.android.xposed.XposedBridge
import de.robv.android.xposed.XposedHelpers

/**
 * Hook 基类 — 所有hook包装在try-catch中
 * - 失败只打warning，不会导致模块崩溃
 * - 兼容其他同时hook同一函数的模块
 */
object XtcHookBase {

    private const val TAG = "XtcFreedom"

    /**
     * 安全的findAndHookMethod包装
     * @param configKey HookConfig中的key，用于检查开关
     * @param clazz 目标类
     * @param methodName 方法名
     * @param paramTypes 参数类型
     * @param callback 实际hook逻辑
     */
    fun hookMethodSafe(
        configKey: String,
        clazz: Class<*>?,
        methodName: String,
        vararg paramTypes: Any?,
        callback: XC_MethodHook
    ) {
        if (!HookConfig.isHookEnabled(configKey)) {
            Log.d(TAG, "Skipped (disabled): $methodName")
            return
        }
        if (clazz == null) {
            Log.w(TAG, "Class not found for $methodName, skipping")
            return
        }
        try {
            XposedHelpers.findAndHookMethod(clazz, methodName, *paramTypes, callback)
            Log.d(TAG, "Hooked: ${clazz.simpleName}.$methodName")
        } catch (e: Throwable) {
            Log.w(TAG, "Hook failed (${clazz.simpleName}.$methodName): ${e.message}")
        }
    }

    /**
     * 安全的hook所有重载方法
     */
    fun hookAllMethodsSafe(
        configKey: String,
        clazz: Class<*>?,
        methodName: String,
        callback: XC_MethodHook
    ) {
        if (!HookConfig.isHookEnabled(configKey)) {
            Log.d(TAG, "Skipped (disabled): $methodName")
            return
        }
        if (clazz == null) {
            Log.w(TAG, "Class not found for $methodName, skipping")
            return
        }
        try {
            XposedBridge.hookAllMethods(clazz, methodName, callback)
            Log.d(TAG, "Hooked all: ${clazz.simpleName}.$methodName")
        } catch (e: Throwable) {
            Log.w(TAG, "Hook all failed (${clazz.simpleName}.$methodName): ${e.message}")
        }
    }

    /**
     * 安全 hook: 按方法签名(返回值+参数类型)查找 — 版本无关,不依赖混淆方法名
     * 适用于方法名在不同桌面版本可能变化(如 mo20818a → mo12345a)的场景
     *
     * @param configKey HookConfig key
     * @param clazz 目标类
     * @param returnType 返回值类型 (Void.TYPE 表示 void)
     * @param paramTypes 参数类型数组
     * @param callback hook 回调
     */
    fun hookBySignature(
        configKey: String,
        clazz: Class<*>?,
        returnType: Class<*>,
        paramTypes: Array<Class<*>>,
        callback: XC_MethodHook
    ) {
        if (!HookConfig.isHookEnabled(configKey)) {
            Log.d(TAG, "Skipped (disabled): signature-hook")
            return
        }
        if (clazz == null) {
            Log.w(TAG, "Class not found for signature-hook, skipping")
            return
        }
        try {
            for (m in clazz.declaredMethods) {
                if (m.returnType == returnType &&
                    java.util.Arrays.equals(m.parameterTypes, paramTypes)
                ) {
                    XposedBridge.hookMethod(m, callback)
                    Log.d(TAG, "Hooked by sig: ${clazz.simpleName}.${m.name}(${paramTypes.joinToString { it.simpleName }})")
                    return
                }
            }
            Log.w(TAG, "No method found in ${clazz.simpleName} with return=$returnType params=${paramTypes.joinToString { it.simpleName }}")
        } catch (e: Throwable) {
            Log.w(TAG, "Signature hook failed (${clazz.simpleName}): ${e.message}")
        }
    }

    /**
     * 按类名查找类（安全）
     */
    fun findClassSafe(classLoader: ClassLoader?, className: String): Class<*>? {
        if (classLoader == null) return null
        return try {
            XposedHelpers.findClass(className, classLoader)
        } catch (e: Throwable) {
            Log.w(TAG, "Class not found: $className — ${e.message}")
            null
        }
    }
}
