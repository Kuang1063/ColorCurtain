package com.example.solidbg

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** 屏幕方向模式 */
internal const val ORIENTATION_SYSTEM = 0      // 跟随系统（默认）：转动后出现系统小提示，点了才转
internal const val ORIENTATION_PORTRAIT = 1    // 强制竖屏
internal const val ORIENTATION_LANDSCAPE = 2   // 强制横屏
internal const val ORIENTATION_SENSOR = 3      // 自动跟随设备传感器（无视系统"锁定方向"）

private val ORIENTATION_OPTIONS = listOf(
    ORIENTATION_SYSTEM to (
        "跟随系统（默认）" to "手机旋转后角落会出现系统旋转小提示，点它才转屏"),
    ORIENTATION_PORTRAIT to (
        "强制竖屏" to "始终竖屏显示，不响应旋转"),
    ORIENTATION_LANDSCAPE to (
        "强制横屏" to "始终横屏显示，适合投影 / 垫屏 / 横放"),
    ORIENTATION_SENSOR to (
        "自动横竖屏" to "不受系统「锁定方向」影响，转动手机立刻跟着转")
)

@Composable
internal fun SettingsPanel(
    orientation: Int,
    onOrientationChange: (Int) -> Unit,
    onClose: () -> Unit,
) {
    val p = panelPalette()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = p.panel,
            shadowElevation = 16.dp,
            modifier = Modifier
                .fillMaxWidth(0.88f)
                .widthIn(max = 300.dp)
                .border(1.dp, p.border, RoundedCornerShape(22.dp))
        ) {
            Column(
                modifier = Modifier
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Text("设置", color = p.text, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)

                Spacer(Modifier.height(12.dp))

                Text("屏幕方向", color = p.faint, fontSize = 10.sp)

                Spacer(Modifier.height(4.dp))

                ORIENTATION_OPTIONS.forEach { (value, pair) ->
                    val title = pair.first
                    val subtitle = pair.second
                    val selected = orientation == value
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onOrientationChange(value) }
                            .padding(vertical = 8.dp, horizontal = 2.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(18.dp)
                                .clip(CircleShape)
                                .border(
                                    width = if (selected) 2.dp else 1.5.dp,
                                    color = if (selected) p.accent else p.hint,
                                    shape = CircleShape
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            if (selected) {
                                Box(
                                    modifier = Modifier
                                        .size(8.dp)
                                        .clip(CircleShape)
                                        .background(p.accent)
                                )
                            }
                        }
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(
                                text = title,
                                color = if (selected) p.text else p.hint,
                                fontSize = 13.sp,
                                fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal
                            )
                            Spacer(Modifier.height(2.dp))
                            Text(
                                text = subtitle,
                                color = p.faint,
                                fontSize = 10.sp,
                                lineHeight = 13.sp
                            )
                        }
                    }
                }

                Spacer(Modifier.height(14.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(
                        onClick = onClose,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = p.accent,
                            contentColor = Color.White
                        )
                    ) {
                        Text("完成", fontSize = 13.sp)
                    }
                }
            }
        }
    }
}
