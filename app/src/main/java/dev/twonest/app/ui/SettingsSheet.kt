package dev.twonest.app.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import dev.twonest.app.web.AppProfile

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsSheet(
    app: AppProfile,
    themeMode: Int,
    onThemeMode: (Int) -> Unit,
    expressive: Boolean,
    onExpressive: (Boolean) -> Unit,
    adFilter: Boolean,
    onAdFilter: (Boolean) -> Unit,
    desktopUa: Boolean,
    onDesktopUa: (Boolean) -> Unit,
    onOpenAccount: () -> Unit,
    onOpenInBrowser: () -> Unit,
    onClearSite: () -> Unit,
    onDismiss: () -> Unit,
) {
    val themeLabels = listOf("跟随系统", "浅色", "深色")

    ModalBottomSheet(onDismissRequest = onDismiss) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = app.name,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.weight(1f),
                )
                IconButton(onClick = onOpenInBrowser) {
                    Icon(AppIcons.OpenInBrowser, contentDescription = "用浏览器打开")
                }
            }

            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                themeLabels.forEachIndexed { i, label ->
                    SegmentedButton(
                        selected = themeMode == i,
                        onClick = { onThemeMode(i) },
                        shape = SegmentedButtonDefaults.itemShape(index = i, count = themeLabels.size),
                        label = { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                    )
                }
            }

            SwitchRow(
                title = "表现力动效",
                subtitle = "MotionScheme.expressive()；关掉退回标准动效",
                checked = expressive,
                onCheckedChange = onExpressive,
            )

            HorizontalDivider()

            SwitchRow(
                title = "去广告",
                subtitle = "按广告容器和「广告 / 赞助」角标清扫，跟着页面滚动持续生效",
                checked = adFilter,
                onCheckedChange = onAdFilter,
            )

            SwitchRow(
                title = "桌面版 UA",
                subtitle = "去掉 wv 标识的桌面 Chrome + 1:1 视口；关掉用移动 UA",
                checked = desktopUa,
                onCheckedChange = onDesktopUa,
            )

            HorizontalDivider()

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FilledTonalButton(onClick = onOpenAccount, modifier = Modifier.weight(1f)) {
                    Text("登录 / 账号")
                }
                FilledTonalButton(onClick = onClearSite) {
                    Text("清除 Cookie")
                }
            }

            Text(
                text = "双栖 0.2.0 · 只做外壳，内容全部由官网渲染 · 非官方应用，与" +
                    "小红书、抖音及各自公司无任何关联",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun SwitchRow(
    title: String,
    subtitle: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Column(modifier = Modifier.weight(1f)) {
            Text(title, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
