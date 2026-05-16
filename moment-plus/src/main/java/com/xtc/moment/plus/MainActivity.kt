package com.xtc.moment.plus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        MomentConfig.init(this)

        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MomentSettingsScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MomentSettingsScreen() {
    val enabled by mutableStateOf(MomentConfig.isEnabled())
    val iconMode by mutableStateOf(MomentConfig.getIconMode())
    val imageAppName by mutableStateOf(MomentConfig.getImageAppName())
    val imageContent by mutableStateOf(MomentConfig.getImageContent())
    val textAppName by mutableStateOf(MomentConfig.getTextAppName())
    val textContent by mutableStateOf(MomentConfig.getTextContent())
    val videoAppName by mutableStateOf(MomentConfig.getVideoAppName())
    val videoContent by mutableStateOf(MomentConfig.getVideoContent())
    val location by mutableStateOf(MomentConfig.getLocation())
    val clearLocationTag by mutableStateOf(MomentConfig.isClearLocationTag())

    var enabledState by mutableStateOf(enabled)
    var iconModeState by mutableStateOf(iconMode)
    var imageAppNameState by mutableStateOf(imageAppName)
    var imageContentState by mutableStateOf(imageContent)
    var textAppNameState by mutableStateOf(textAppName)
    var textContentState by mutableStateOf(textContent)
    var videoAppNameState by mutableStateOf(videoAppName)
    var videoContentState by mutableStateOf(videoContent)
    var locationState by mutableStateOf(location)
    var clearLocationTagState by mutableStateOf(clearLocationTag)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("时刻/朋友圈 个性化") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // 总开关
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("启用 Moment 自定义", modifier = Modifier.weight(1f))
                Switch(
                    checked = enabledState,
                    onCheckedChange = {
                        enabledState = it
                        MomentConfig.setEnabled(it)
                    }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 图标模式
            Text("图标模式", style = MaterialTheme.typography.titleSmall)
            Row(modifier = Modifier.padding(top = 4.dp)) {
                FilterChip(
                    selected = iconModeState == MomentConfig.ICON_MODE_ORIGINAL,
                    onClick = {
                        iconModeState = MomentConfig.ICON_MODE_ORIGINAL
                        MomentConfig.setIconMode(MomentConfig.ICON_MODE_ORIGINAL)
                    },
                    label = { Text("保留原始图标") },
                    modifier = Modifier.padding(end = 8.dp)
                )
                FilterChip(
                    selected = iconModeState == MomentConfig.ICON_MODE_CLEAR,
                    onClick = {
                        iconModeState = MomentConfig.ICON_MODE_CLEAR
                        MomentConfig.setIconMode(MomentConfig.ICON_MODE_CLEAR)
                    },
                    label = { Text("清除图标") }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 图片发表
            Text("图片发表", style = MaterialTheme.typography.titleSmall)
            OutlinedTextField(
                value = imageAppNameState,
                onValueChange = {
                    imageAppNameState = it
                    MomentConfig.setImageAppName(it)
                },
                label = { Text("应用名称") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = imageContentState,
                onValueChange = {
                    imageContentState = it
                    MomentConfig.setImageContent(it)
                },
                label = { Text("内容") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 文字发表
            Text("文字发表", style = MaterialTheme.typography.titleSmall)
            OutlinedTextField(
                value = textAppNameState,
                onValueChange = {
                    textAppNameState = it
                    MomentConfig.setTextAppName(it)
                },
                label = { Text("应用名称") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = textContentState,
                onValueChange = {
                    textContentState = it
                    MomentConfig.setTextContent(it)
                },
                label = { Text("内容") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 视频发表
            Text("视频发表", style = MaterialTheme.typography.titleSmall)
            OutlinedTextField(
                value = videoAppNameState,
                onValueChange = {
                    videoAppNameState = it
                    MomentConfig.setVideoAppName(it)
                },
                label = { Text("应用名称") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = videoContentState,
                onValueChange = {
                    videoContentState = it
                    MomentConfig.setVideoContent(it)
                },
                label = { Text("内容") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 位置
            Text("位置", style = MaterialTheme.typography.titleSmall)
            OutlinedTextField(
                value = locationState,
                onValueChange = {
                    locationState = it
                    MomentConfig.setLocation(it)
                },
                label = { Text("自定义位置文本") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("清除位置标签", modifier = Modifier.weight(1f))
                Switch(
                    checked = clearLocationTagState,
                    onCheckedChange = {
                        clearLocationTagState = it
                        MomentConfig.setClearLocationTag(it)
                    }
                )
            }
        }
    }
}
