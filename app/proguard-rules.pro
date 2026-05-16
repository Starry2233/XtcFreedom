# Xposed — keep entry point
-keep class com.xtc.freedom.XtcFreedomModule

# Keep all hook classes (reflective access)
-keep class com.xtc.freedom.hooks.** { *; }

# Keep HookConfig (used via XSharedPreferences)
-keep class com.xtc.freedom.pref.HookConfig { *; }
