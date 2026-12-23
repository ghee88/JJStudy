package com.jjstudy.app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Backspace
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.ui.theme.SumikkoBorder
import com.jjstudy.app.ui.theme.SumikkoBrown
import com.jjstudy.app.ui.theme.SumikkoCreamWarm
import com.jjstudy.app.ui.theme.SumikkoMint
import com.jjstudy.app.ui.theme.SumikkoMintDark
import com.jjstudy.app.ui.theme.SumikkoPink
import com.jjstudy.app.ui.theme.SumikkoPinkAccent

/**
 * 화면 가장 하단에 배치되는 3x4 전화번호 배열 숫자 키패드:
 * 1 2 3
 * 4 5 6
 * 7 8 9
 * ← 0 ✓
 */
@Composable
fun NumericKeypad(
    canSubmit: Boolean,
    canBackspace: Boolean,
    onDigitClick: (Int) -> Unit,
    onBackspaceClick: () -> Unit,
    onSubmitClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp),
        color = Color.White.copy(alpha = 0.96f),
        border = BorderStroke(1.5.dp, SumikkoBorder),
        shadowElevation = 6.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Rows 1~3: 1-3, 4-6, 7-9
            listOf(
                listOf(1, 2, 3),
                listOf(4, 5, 6),
                listOf(7, 8, 9)
            ).forEach { rowDigits ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    rowDigits.forEach { digit ->
                        DigitKeyButton(
                            digit = digit,
                            onClick = { onDigitClick(digit) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }

            // Row 4: Backspace | 0 | OK
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    onClick = onBackspaceClick,
                    enabled = canBackspace,
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = if (canBackspace) SumikkoPink else SumikkoCreamWarm,
                    border = BorderStroke(
                        1.5.dp,
                        if (canBackspace) SumikkoPinkAccent else SumikkoBorder
                    ),
                    shadowElevation = if (canBackspace) 2.dp else 0.dp
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.Backspace,
                            contentDescription = "지우기",
                            tint = if (canBackspace) SumikkoBrown else SumikkoBrown.copy(alpha = 0.35f)
                        )
                    }
                }

                DigitKeyButton(
                    digit = 0,
                    onClick = { onDigitClick(0) },
                    modifier = Modifier.weight(1f)
                )

                Surface(
                    onClick = onSubmitClick,
                    enabled = canSubmit,
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = if (canSubmit) SumikkoMint else SumikkoCreamWarm,
                    border = BorderStroke(
                        1.5.dp,
                        if (canSubmit) SumikkoMintDark else SumikkoBorder
                    ),
                    shadowElevation = if (canSubmit) 2.dp else 0.dp
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Check,
                            contentDescription = "확인",
                            tint = if (canSubmit) SumikkoBrown else SumikkoBrown.copy(alpha = 0.35f)
                        )
                        Text(
                            text = " OK",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = if (canSubmit) SumikkoBrown else SumikkoBrown.copy(alpha = 0.35f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DigitKeyButton(
    digit: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(54.dp),
        shape = RoundedCornerShape(16.dp),
        color = SumikkoCreamWarm,
        border = BorderStroke(1.5.dp, SumikkoBorder),
        shadowElevation = 2.dp
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = digit.toString(),
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = SumikkoBrown
            )
        }
    }
}
