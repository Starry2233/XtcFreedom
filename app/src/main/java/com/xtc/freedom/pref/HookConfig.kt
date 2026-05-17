package com.xtc.freedom.pref

import android.content.Context
import android.content.SharedPreferences

/**
 * Hook开关配置 — 使用 SharedPreferences (shared_pref.xml) 存储
 * Xposed 侧通过 XSharedPreferences 读取同一文件
 */
object HookConfig {

    private const val PREF_NAME = "hook_config"

    // ======== SystemServer Hooks ========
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

    // ======== RAM/后台管理策略 ========
    const val KEY_RAM_POLICY = "hook_ram_policy"
    // 0=默认不hook, 1=禁用杀后台, 2=墓碑模式(冻结)

    fun getRamPolicy(): Int = prefs?.getInt(KEY_RAM_POLICY, 0) ?: 0
    fun setRamPolicy(value: Int) { prefs?.edit()?.putInt(KEY_RAM_POLICY, value)?.apply() }

    // ======== Launcher Hooks ========
    const val KEY_CLASS_MODE = "hook_class_mode"
    const val KEY_SLEEP_MODE = "hook_sleep_mode"
    const val KEY_OFFICIAL_DISABLE = "hook_official_disable"
    const val KEY_LAUNCHER_APP_DISABLE = "hook_launcher_app_disable"
    const val KEY_LAUNCHER_BEHAVIOR = "hook_launcher_behavior"
    const val KEY_LOG_COLLECT = "hook_log_collect"
    const val KEY_LAUNCHER_ANTI = "hook_launcher_anti"
    const val KEY_FORCE_UPDATE = "hook_force_update"

    // 所有hook默认开启
    val ALL_KEYS = listOf(
        KEY_ROOT_DETECTION, KEY_BOOT_REBOOT, KEY_CLOUD_CONTROL,
        KEY_REMOTE_UNINSTALL, KEY_SE_EXCEPTION, KEY_ANTI_ADDICTION_SYS,
        KEY_APP_DISABLE, KEY_NETWORK_BLOCK, KEY_MODULE_SWITCH,
        KEY_BEHAVIOR_UPLOAD,
        KEY_CLASS_MODE, KEY_SLEEP_MODE, KEY_OFFICIAL_DISABLE,
        KEY_LAUNCHER_APP_DISABLE,
        KEY_LAUNCHER_BEHAVIOR, KEY_LOG_COLLECT, KEY_LAUNCHER_ANTI,
        KEY_FORCE_UPDATE
    ).map { it to true }.toMap()

    private var prefs: SharedPreferences? = null
    private var xPrefs: de.robv.android.xposed.XSharedPreferences? = null

    /** UI侧初始化 */
    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        // 首次写入默认值 (使用contains避免Boolean→String转换异常)
        val editor = prefs!!.edit()
        ALL_KEYS.forEach { (key, default) ->
            if (!prefs!!.contains(key)) {
                editor.putBoolean(key, default)
            }
        }
        editor.apply()
    }

    /** Xposed侧初始化 */
    fun initForXposed() {
        xPrefs = de.robv.android.xposed.XSharedPreferences(
            "com.xtc.freedom", PREF_NAME
        )
        xPrefs?.makeWorldReadable()
    }

    /** Xposed侧: 读取开关状态 (每次 reload 确保持续最新) */
    fun isHookEnabled(key: String): Boolean {
        if (xPrefs != null) {
            try {
                xPrefs!!.reload()
                return xPrefs!!.getBoolean(key, ALL_KEYS[key] ?: true)
            } catch (_: Throwable) {}
        }
        if (prefs != null) {
            return prefs!!.getBoolean(key, ALL_KEYS[key] ?: true)
        }
        return ALL_KEYS[key] ?: true
    }

    /** UI侧: 写入开关状态 */
    fun setHookEnabled(key: String, enabled: Boolean) {
        prefs?.edit()?.putBoolean(key, enabled)?.apply()
    }

    /** UI侧: 读取开关状态 */
    fun isHookEnabledUI(key: String): Boolean {
        return prefs?.getBoolean(key, ALL_KEYS[key] ?: true) ?: true
    }

    /** Xposed侧: 读取 RAM 策略 */
    fun getRamPolicyXposed(): Int {
        if (xPrefs != null) {
            try {
                xPrefs!!.reload()
                return xPrefs!!.getInt(KEY_RAM_POLICY, 0)
            } catch (_: Throwable) {}
        }
        return 0
    }
}
