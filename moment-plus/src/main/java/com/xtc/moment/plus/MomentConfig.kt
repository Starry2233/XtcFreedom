package com.xtc.moment.plus

import android.content.Context
import android.content.SharedPreferences
import de.robv.android.xposed.XSharedPreferences

/**
 * Moment 自定义配置 — SharedPreferences 存储
 */
object MomentConfig {

    private const val PREF_NAME = "moment_config"
    private const val APP_PACKAGE = "com.xtc.moment.plus"

    const val KEY_ENABLED = "moment_enabled"
    const val KEY_ICON_MODE = "moment_icon_mode"
    const val ICON_MODE_ORIGINAL = "original"
    const val ICON_MODE_CLEAR = "clear"

    const val KEY_IMAGE_APP_NAME = "moment_image_app_name"
    const val KEY_IMAGE_CONTENT = "moment_image_content"
    const val KEY_TEXT_APP_NAME = "moment_text_app_name"
    const val KEY_TEXT_CONTENT = "moment_text_content"
    const val KEY_VIDEO_APP_NAME = "moment_video_app_name"
    const val KEY_VIDEO_CONTENT = "moment_video_content"
    const val KEY_LOCATION = "moment_location"
    const val KEY_CLEAR_LOCATION_TAG = "moment_clear_location_tag"

    private var prefs: SharedPreferences? = null
    private var xPrefs: XSharedPreferences? = null

    /** UI 侧初始化 */
    fun init(context: Context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = prefs!!.edit()
        if (!prefs!!.contains(KEY_ENABLED)) editor.putBoolean(KEY_ENABLED, false)
        if (!prefs!!.contains(KEY_ICON_MODE)) editor.putString(KEY_ICON_MODE, ICON_MODE_ORIGINAL)
        if (!prefs!!.contains(KEY_IMAGE_APP_NAME)) editor.putString(KEY_IMAGE_APP_NAME, "")
        if (!prefs!!.contains(KEY_IMAGE_CONTENT)) editor.putString(KEY_IMAGE_CONTENT, "")
        if (!prefs!!.contains(KEY_TEXT_APP_NAME)) editor.putString(KEY_TEXT_APP_NAME, "")
        if (!prefs!!.contains(KEY_TEXT_CONTENT)) editor.putString(KEY_TEXT_CONTENT, "")
        if (!prefs!!.contains(KEY_VIDEO_APP_NAME)) editor.putString(KEY_VIDEO_APP_NAME, "")
        if (!prefs!!.contains(KEY_VIDEO_CONTENT)) editor.putString(KEY_VIDEO_CONTENT, "")
        if (!prefs!!.contains(KEY_LOCATION)) editor.putString(KEY_LOCATION, "")
        if (!prefs!!.contains(KEY_CLEAR_LOCATION_TAG)) editor.putBoolean(KEY_CLEAR_LOCATION_TAG, false)
        editor.apply()
    }

    /** Xposed 侧初始化 */
    fun initForXposed() {
        try {
            xPrefs = XSharedPreferences(APP_PACKAGE, PREF_NAME)
            xPrefs?.makeWorldReadable()
        } catch (e: Throwable) {
            android.util.Log.w("MomentPlus", "XSharedPreferences init: ${e.message}")
        }
    }

    fun isEnabled(): Boolean = readBool(KEY_ENABLED, false)
    fun getIconMode(): String = readString(KEY_ICON_MODE, ICON_MODE_ORIGINAL)
    fun getImageAppName(): String = readString(KEY_IMAGE_APP_NAME, "")
    fun getImageContent(): String = readString(KEY_IMAGE_CONTENT, "")
    fun getTextAppName(): String = readString(KEY_TEXT_APP_NAME, "")
    fun getTextContent(): String = readString(KEY_TEXT_CONTENT, "")
    fun getVideoAppName(): String = readString(KEY_VIDEO_APP_NAME, "")
    fun getVideoContent(): String = readString(KEY_VIDEO_CONTENT, "")
    fun getLocation(): String = readString(KEY_LOCATION, "")
    fun isClearLocationTag(): Boolean = readBool(KEY_CLEAR_LOCATION_TAG, false)

    fun setEnabled(v: Boolean) { write(KEY_ENABLED, v) }
    fun setIconMode(v: String) { write(KEY_ICON_MODE, v) }
    fun setImageAppName(v: String) { write(KEY_IMAGE_APP_NAME, v) }
    fun setImageContent(v: String) { write(KEY_IMAGE_CONTENT, v) }
    fun setTextAppName(v: String) { write(KEY_TEXT_APP_NAME, v) }
    fun setTextContent(v: String) { write(KEY_TEXT_CONTENT, v) }
    fun setVideoAppName(v: String) { write(KEY_VIDEO_APP_NAME, v) }
    fun setVideoContent(v: String) { write(KEY_VIDEO_CONTENT, v) }
    fun setLocation(v: String) { write(KEY_LOCATION, v) }
    fun setClearLocationTag(v: Boolean) { write(KEY_CLEAR_LOCATION_TAG, v) }

    private fun readBool(key: String, def: Boolean): Boolean {
        if (xPrefs != null) {
            try {
                xPrefs!!.reload()
                return xPrefs!!.getBoolean(key, def)
            } catch (_: Throwable) {}
        }
        return prefs?.getBoolean(key, def) ?: def
    }

    private fun readString(key: String, def: String): String {
        if (xPrefs != null) {
            try {
                xPrefs!!.reload()
                return xPrefs!!.getString(key, def) ?: def
            } catch (_: Throwable) {}
        }
        return prefs?.getString(key, def) ?: def
    }

    private fun write(key: String, value: Any) {
        val e = prefs?.edit() ?: return
        when (value) {
            is Boolean -> e.putBoolean(key, value)
            is String -> e.putString(key, value)
        }
        e.apply()
    }
}
