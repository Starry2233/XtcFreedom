package com.xtc.freedom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.xtc.freedom.pref.HookConfig

private val WeChatGreen = androidx.compose.ui.graphics.Color(0xFF07C160)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        HookConfig.init(this)
        setContent {
            MaterialTheme(
                colorScheme = if (isSystemInDarkTheme()) darkColorScheme(
                    primary = WeChatGreen,
                    surface = androidx.compose.ui.graphics.Color(0xFF1E1E1E),
                    surfaceVariant = androidx.compose.ui.graphics.Color(0xFF2C2C2C),
                    onSurface = androidx.compose.ui.graphics.Color(0xFFE0E0E0),
                    onSurfaceVariant = androidx.compose.ui.graphics.Color(0xFFAAAAAA),
                    background = androidx.compose.ui.graphics.Color(0xFF121212),
                ) else lightColorScheme(
                    primary = WeChatGreen,
                    surface = androidx.compose.ui.graphics.Color.White,
                    surfaceVariant = androidx.compose.ui.graphics.Color(0xFFF5F5F5),
                    onSurface = androidx.compose.ui.graphics.Color(0xFF1C1C1E),
                    onSurfaceVariant = androidx.compose.ui.graphics.Color(0xFF8E8E93),
                    background = androidx.compose.ui.graphics.Color(0xFFF2F2F7),
                )
            ) {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    SettingsScreen()
                }
            }
        }
    }
}

@Composable
fun isSystemInDarkTheme(): Boolean = androidx.compose.foundation.isSystemInDarkTheme()

@Composable
fun SettingsScreen() {
    val hooks = remember { mutableStateMapOf<String, Boolean>().apply {
        HookConfig.ALL_KEYS.forEach { (k, _) -> put(k, HookConfig.isHookEnabledUI(k)) }
    }}

    Column(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(12.dp)
    ) {
        BlockquoteBanner("我自飘零久，何时脱桎梏。")

        Spacer(Modifier.height(12.dp))
        SectionHeader("SystemServer Hooks")
        systemServerHooks.forEach { (t, s, k) -> HookCard(t, s, k, hooks) }

        Spacer(Modifier.height(8.dp))
        SectionHeader("Launcher Hooks")
        launcherHooks.forEach { (t, s, k) -> HookCard(t, s, k, hooks) }

        Spacer(Modifier.height(24.dp))
    }
}

@Composable
fun BlockquoteBanner(text: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surface)
            .padding(12.dp)
    ) {
        Box(
            modifier = Modifier
                .width(3.dp)
                .height(32.dp)
                .clip(RoundedCornerShape(2.dp))
                .background(WeChatGreen)
                .align(Alignment.CenterVertically)
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text,
            fontSize = 13.sp,
            fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.align(Alignment.CenterVertically)
        )
    }
}

@Composable
fun SectionHeader(title: String) = Text(
    title, fontSize = 11.sp, fontWeight = FontWeight.SemiBold,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
    modifier = Modifier.padding(start = 8.dp, top = 16.dp, bottom = 6.dp)
)

@Composable
fun HookCard(title: String, subtitle: String, key: String, hooks: MutableMap<String, Boolean>) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth().padding(vertical = 3.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f).padding(end = 10.dp)) {
                Text(title, fontSize = 13.sp, color = MaterialTheme.colorScheme.onSurface)
                Text(subtitle, fontSize = 10.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Switch(
                checked = hooks[key] ?: true,
                onCheckedChange = { hooks[key] = it; HookConfig.setHookEnabled(key, it) },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = WeChatGreen,
                    checkedTrackColor = WeChatGreen.copy(alpha = 0.4f),
                    uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant,
                )
            )
        }
    }
}

private val systemServerHooks = listOf(
    Triple("Root\u68C0\u6D4B", "\u7981\u7528 isDRed / xsesCR / checkRootMethod2", HookConfig.KEY_ROOT_DETECTION),
    Triple("Bootloader\u91CD\u542F", "\u62E6\u622A phase 550 \u91CD\u542F", HookConfig.KEY_BOOT_REBOOT),
    Triple("\u4E91\u63A7\u6307\u4EE4", "\u62E6\u622A processServerPush", HookConfig.KEY_CLOUD_CONTROL),
    Triple("\u8FDC\u7A0B\u5378\u8F7D", "\u62E6\u622A SystemExceptionManager uninstall", HookConfig.KEY_REMOTE_UNINSTALL),
    Triple("\u5206\u533A\u6821\u9A8C\u4E0A\u62A5", "\u62E6\u622A logSeException", HookConfig.KEY_SE_EXCEPTION),
    Triple("\u9632\u6C89\u8FF7(SystemServer)", "\u62E6\u622A notifyAppState / sendDataToApp", HookConfig.KEY_ANTI_ADDICTION_SYS),
    Triple("\u5E94\u7528\u7981\u7528", "\u62E6\u622A doDisableApp / disableApp", HookConfig.KEY_APP_DISABLE),
    Triple("\u65AD\u7F51\u63A7\u5236", "\u62E6\u622A doDenyNetworkAccessApp", HookConfig.KEY_NETWORK_BLOCK),
    Triple("ModuleSwitch\u8986\u76D6", "\u5F3A\u5236\u5173\u95ED\u6240\u6709\u4E91\u63A7\u5F00\u5173", HookConfig.KEY_MODULE_SWITCH),
    Triple("\u884C\u4E3A\u6570\u636E\u4E0A\u62A5", "\u62E6\u622A XtcBehavior.sendData", HookConfig.KEY_BEHAVIOR_UPLOAD),
)

private val launcherHooks = listOf(
    Triple("\u4E0A\u8BFE\u7981\u7528", "\u7981\u7528 ClassMode \u6A21\u5F0F", HookConfig.KEY_CLASS_MODE),
    Triple("\u7761\u7720\u7981\u7528", "\u7981\u7528 SleepMode \u6A21\u5F0F", HookConfig.KEY_SLEEP_MODE),
    Triple("\u5B98\u65B9\u7981\u7528", "\u7981\u7528 OfficialDisable \u6A21\u5F0F", HookConfig.KEY_OFFICIAL_DISABLE),
    Triple("Launcher\u5927\u6570\u636E\u4E0A\u62A5", "\u62E6\u622A BehaviorUtil", HookConfig.KEY_LAUNCHER_BEHAVIOR),
    Triple("\u65E5\u5FD7\u91C7\u96C6", "\u62E6\u622A LogCollectServiceImpl", HookConfig.KEY_LOG_COLLECT),
    Triple("Launcher\u9632\u6C89\u8FF7", "\u62E6\u622A AntiAddictionManager", HookConfig.KEY_LAUNCHER_ANTI),
    Triple("\u4E91\u63A7\u5E94\u7528\u4E0B\u67B6", "\u62E6\u622A RestrictAppsService.isRestricted", HookConfig.KEY_LAUNCHER_APP_DISABLE),
    Triple("\u5F3A\u5236\u7248\u672C\u4E0A\u62A5", "\u62E6\u622A AppVersionServeImpl.forceUpdate", HookConfig.KEY_FORCE_UPDATE),
)
