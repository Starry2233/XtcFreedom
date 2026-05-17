package com.xtc.freedom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner
import androidx.navigationevent.compose.rememberNavigationEventDispatcherOwner
import com.xtc.freedom.pref.HookConfig
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.DropdownItem
import top.yukonga.miuix.kmp.basic.Scaffold
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.preference.OverlaySpinnerPreference
import top.yukonga.miuix.kmp.preference.SwitchPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme
import top.yukonga.miuix.kmp.theme.darkColorScheme
import top.yukonga.miuix.kmp.theme.lightColorScheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        HookConfig.init(this)
        setContent {
            val colors = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()
            val density = LocalDensity.current
            val scale = 0.775f
            val dispatcherOwner = rememberNavigationEventDispatcherOwner()
            CompositionLocalProvider(
                LocalDensity provides Density(density.density * scale, density.fontScale * scale),
                LocalNavigationEventDispatcherOwner provides dispatcherOwner
            ) {
                MiuixTheme(colors = colors) {
                    Scaffold {
                        SettingsScreen()
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen() {
    val hooks = remember {
        mutableStateMapOf<String, Boolean>().apply {
            HookConfig.ALL_KEYS.forEach { (k, _) -> put(k, HookConfig.isHookEnabledUI(k)) }
        }
    }

    val ramPolicy = remember { mutableIntStateOf(HookConfig.getRamPolicy()) }

    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
    ) {
        SmallTitle(text = "SystemServer Hooks")
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        ) {
            systemServerHooks.forEach { (t, s, k) ->
                SwitchPreference(
                    checked = hooks[k] ?: true,
                    onCheckedChange = { hooks[k] = it; HookConfig.setHookEnabled(k, it) },
                    title = t,
                    summary = s,
                )
            }
            OverlaySpinnerPreference(
                title = "控制后台管理实现",
                summary = when (ramPolicy.intValue) {
                    0 -> "不干预系统原有策略"
                    1 -> "禁止系统杀后台进程"
                    2 -> "杀后台改为冻结，返回时自动恢复"
                    else -> ""
                },
                items = listOf(
                    DropdownItem(text = "默认后台管控", summary = "不干预系统原有策略"),
                    DropdownItem(text = "禁用后台管控", summary = "禁止系统杀后台进程"),
                    DropdownItem(text = "墓碑模式", summary = "杀后台改为冻结，返回时自动恢复"),
                ),
                selectedIndex = ramPolicy.intValue,
                onSelectedIndexChange = {
                    ramPolicy.intValue = it
                    HookConfig.setRamPolicy(it)
                },
            )
        }

        SmallTitle(text = "Launcher Hooks")
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        ) {
            launcherHooks.forEach { (t, s, k) ->
                SwitchPreference(
                    checked = hooks[k] ?: true,
                    onCheckedChange = { hooks[k] = it; HookConfig.setHookEnabled(k, it) },
                    title = t,
                    summary = s,
                )
            }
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
