package com.jjstudy.app.ui.math

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jjstudy.app.domain.model.AddSubOperation
import com.jjstudy.app.domain.model.CarryOption
import com.jjstudy.app.domain.model.HanjaGrade
import com.jjstudy.app.domain.model.HanjaRangeMode
import com.jjstudy.app.domain.model.MathTopic
import com.jjstudy.app.domain.model.QuestionOrder
import com.jjstudy.app.domain.model.QuizSettings
import com.jjstudy.app.domain.model.WrongAnswerMode
import com.jjstudy.app.ui.theme.AppTheme
import com.jjstudy.app.ui.theme.ChiikawaPink
import com.jjstudy.app.ui.theme.ChiikawaPinkAccent
import com.jjstudy.app.ui.theme.LocalAppPalette
import com.jjstudy.app.ui.theme.LocalAppTheme
import com.jjstudy.app.ui.theme.SumikkoBorder
import com.jjstudy.app.ui.theme.SumikkoBrown
import com.jjstudy.app.ui.theme.SumikkoBrownLight
import com.jjstudy.app.ui.theme.SumikkoCream
import com.jjstudy.app.ui.theme.SumikkoCreamWarm
import com.jjstudy.app.ui.theme.SumikkoError
import com.jjstudy.app.ui.theme.SumikkoLavender
import com.jjstudy.app.ui.theme.SumikkoMint
import com.jjstudy.app.ui.theme.SumikkoMintDark
import com.jjstudy.app.ui.theme.SumikkoPink
import com.jjstudy.app.ui.theme.SumikkoPinkAccent
import com.jjstudy.app.ui.theme.SumikkoSky
import com.jjstudy.app.ui.theme.SumikkoSkyAccent

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun QuizSettingsSheet(
    topic: MathTopic,
    initialSettings: QuizSettings,
    applyButtonText: String = "설정 적용하고 새로 시작하기",
    onDismiss: () -> Unit,
    onApply: (QuizSettings) -> Unit,
    developerMode: Boolean = false,
    onToggleDeveloperMode: ((Boolean) -> Unit)? = null,
    appTheme: AppTheme = LocalAppTheme.current,
    onChangeAppTheme: ((AppTheme) -> Unit)? = null,
    onResetAllData: (() -> Unit)? = null
) {
    val palette = LocalAppPalette.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var draft by remember(initialSettings) { mutableStateOf(initialSettings.normalized()) }
    var showResetConfirmDialog by remember { mutableStateOf(false) }
    var showDevPasswordDialog by remember { mutableStateOf(false) }
    var passwordInput by remember { mutableStateOf("") }
    var passwordError by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = palette.sheetBg,
        shape = RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header with fixed top-left Back button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    onClick = onDismiss,
                    shape = CircleShape,
                    color = Color.White,
                    border = BorderStroke(1.5.dp, SumikkoBorder),
                    shadowElevation = 1.dp,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "뒤로 가기",
                            tint = SumikkoBrown,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }

                Text(
                    text = "⚙ 학습 설정",
                    style = MaterialTheme.typography.headlineMedium,
                    fontSize = 21.sp
                )
            }

            // 1. 종목별 설정
            SectionHeader(title = "${topic.emoji} ${topic.shortTitle} 설정")

            when (topic) {
                MathTopic.MULTIPLICATION_TABLE -> {
                    Text(
                        text = "연습할 단 선택 (2~9단, 최소 1개)",
                        style = MaterialTheme.typography.labelLarge
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        (2..9).forEach { dan ->
                            val selected = dan in draft.selectedTables
                            SelectablePill(
                                text = "${dan}단",
                                selected = selected,
                                selectedColor = SumikkoSky,
                                selectedBorder = SumikkoSkyAccent,
                                onClick = {
                                    val next = if (selected) {
                                        if (draft.selectedTables.size > 1) draft.selectedTables - dan else draft.selectedTables
                                    } else {
                                        draft.selectedTables + dan
                                    }
                                    draft = draft.copy(selectedTables = next)
                                }
                            )
                        }
                    }

                    Text(
                        text = "출제 순서",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        QuestionOrder.entries.forEach { order ->
                            SelectablePill(
                                text = order.label,
                                selected = draft.multiplicationOrder == order,
                                selectedColor = SumikkoMint,
                                selectedBorder = SumikkoMintDark,
                                modifier = Modifier.weight(1f),
                                onClick = { draft = draft.copy(multiplicationOrder = order) }
                            )
                        }
                    }

                    if (draft.multiplicationOrder != QuestionOrder.RANDOM) {
                        val cycleSize = draft.selectedTables.size * 9
                        Text(
                            text = "반복 횟수 (1회 = ${cycleSize}문항)",
                            style = MaterialTheme.typography.labelLarge
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            (1..5).forEach { repeat ->
                                SelectablePill(
                                    text = "${repeat}회",
                                    selected = draft.multiplicationRepeatCount == repeat,
                                    selectedColor = SumikkoPink,
                                    selectedBorder = SumikkoPinkAccent,
                                    modifier = Modifier.weight(1f),
                                    onClick = { draft = draft.copy(multiplicationRepeatCount = repeat) }
                                )
                            }
                        }
                    }
                }

                MathTopic.ADDITION_2_PLUS_1 -> {
                    Text(
                        text = "연산 선택",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AddSubOperation.entries.forEach { op ->
                            SelectablePill(
                                text = op.label,
                                selected = draft.addSubOperation == op,
                                selectedColor = SumikkoPink,
                                selectedBorder = SumikkoPinkAccent,
                                modifier = Modifier.weight(1f),
                                onClick = { draft = draft.copy(addSubOperation = op) }
                            )
                        }
                    }

                    Text(
                        text = "앞 수 자릿수 (${QuizSettings.digitKorean(draft.additionLeftDigits)})",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        (1..4).forEach { d ->
                            SelectablePill(
                                text = QuizSettings.digitKorean(d),
                                selected = draft.additionLeftDigits == d,
                                selectedColor = SumikkoSky,
                                selectedBorder = SumikkoSkyAccent,
                                modifier = Modifier.weight(1f),
                                onClick = { draft = draft.copy(additionLeftDigits = d) }
                            )
                        }
                    }

                    Text(
                        text = "뒤 수 자릿수 (${QuizSettings.digitKorean(draft.additionRightDigits)})",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        (1..4).forEach { d ->
                            SelectablePill(
                                text = QuizSettings.digitKorean(d),
                                selected = draft.additionRightDigits == d,
                                selectedColor = SumikkoSky,
                                selectedBorder = SumikkoSkyAccent,
                                modifier = Modifier.weight(1f),
                                onClick = { draft = draft.copy(additionRightDigits = d) }
                            )
                        }
                    }

                    Text(
                        text = "받아올림 / 받아내림 선택",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        CarryOption.entries.forEach { opt ->
                            SelectablePill(
                                text = opt.label,
                                selected = draft.additionCarryOption == opt,
                                selectedColor = SumikkoMint,
                                selectedBorder = SumikkoMintDark,
                                modifier = Modifier.weight(1f),
                                onClick = { draft = draft.copy(additionCarryOption = opt) }
                            )
                        }
                    }
                }

                MathTopic.HANJA_QUIZ, MathTopic.HANJA_MOCK_EXAM -> {
                    Text(
                        text = "대한검정회 급수 선택 (8급 ~ 3급)",
                        style = MaterialTheme.typography.labelLarge
                    )
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        HanjaGrade.entries.forEach { grade ->
                            SelectablePill(
                                text = "${grade.label}(${grade.cumulativeCount}자)",
                                selected = draft.hanjaGrade == grade,
                                selectedColor = SumikkoPink,
                                selectedBorder = SumikkoPinkAccent,
                                onClick = { draft = draft.copy(hanjaGrade = grade) }
                            )
                        }
                    }
                    Text(
                        text = "출제 범위",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        HanjaRangeMode.entries.forEach { mode ->
                            SelectablePill(
                                text = mode.label,
                                selected = draft.hanjaRangeMode == mode,
                                selectedColor = SumikkoMint,
                                selectedBorder = SumikkoMintDark,
                                modifier = Modifier.weight(1f),
                                onClick = { draft = draft.copy(hanjaRangeMode = mode) }
                            )
                        }
                    }
                }
            }

            HorizontalDivider(color = SumikkoBorder)

            // 2. 공통(글로벌) 설정
            SectionHeader(title = "🌟 공통 설정")

            // 앱 테마 선택 (스미코구라시 ↔ 치이카와)
            if (onChangeAppTheme != null) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = "🎨 앱 테마 선택", style = MaterialTheme.typography.labelLarge)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AppTheme.entries.forEach { themeOption ->
                            val selected = appTheme == themeOption
                            SelectablePill(
                                text = "${themeOption.emoji} ${themeOption.label}",
                                selected = selected,
                                selectedColor = if (themeOption == AppTheme.CHIIKAWA) ChiikawaPink else SumikkoMint,
                                selectedBorder = if (themeOption == AppTheme.CHIIKAWA) ChiikawaPinkAccent else SumikkoMintDark,
                                modifier = Modifier.weight(1f),
                                onClick = { onChangeAppTheme(themeOption) }
                            )
                        }
                    }
                }
            }

            // 전체 문항 수 (최소 10문항)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "전체 문항 수 (최소 10문항)", style = MaterialTheme.typography.labelLarge)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        StepperButton(
                            text = "-",
                            enabled = draft.totalQuestions > QuizSettings.MIN_QUESTIONS,
                            onClick = {
                                draft = draft.copy(
                                    totalQuestions = (draft.totalQuestions - 1).coerceAtLeast(QuizSettings.MIN_QUESTIONS)
                                )
                            }
                        )
                        Text(
                            text = "${draft.totalQuestions}문항",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 16.sp,
                            color = SumikkoBrown
                        )
                        StepperButton(
                            text = "+",
                            enabled = draft.totalQuestions < 100,
                            onClick = {
                                draft = draft.copy(totalQuestions = (draft.totalQuestions + 1).coerceAtMost(100))
                            }
                        )
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(10, 15, 20, 30).forEach { preset ->
                        SelectablePill(
                            text = "${preset}문항",
                            selected = draft.totalQuestions == preset,
                            selectedColor = SumikkoMint,
                            selectedBorder = SumikkoMintDark,
                            modifier = Modifier.weight(1f),
                            onClick = { draft = draft.copy(totalQuestions = preset) }
                        )
                    }
                }
            }

            // 문항별 제한시간 (초 단위)
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "문항별 제한시간 (초)", style = MaterialTheme.typography.labelLarge)
                        Text(
                            text = "시간 안에 맞추면 코인·콤보 획득! (초과 시 코인 없음)",
                            style = MaterialTheme.typography.bodyMedium,
                            fontSize = 12.sp
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        StepperButton(
                            text = "-",
                            enabled = draft.questionTimeLimitSeconds > 0,
                            onClick = {
                                draft = draft.copy(
                                    questionTimeLimitSeconds = (draft.questionTimeLimitSeconds - 1).coerceAtLeast(0)
                                )
                            }
                        )
                        Text(
                            text = if (draft.questionTimeLimitSeconds == 0) "없음" else "${draft.questionTimeLimitSeconds}초",
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 15.sp,
                            color = SumikkoBrown
                        )
                        StepperButton(
                            text = "+",
                            enabled = draft.questionTimeLimitSeconds < 120,
                            onClick = {
                                draft = draft.copy(
                                    questionTimeLimitSeconds = (draft.questionTimeLimitSeconds + 1).coerceAtMost(120)
                                )
                            }
                        )
                    }
                }
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(0, 5, 10, 15, 20, 30).forEach { sec ->
                        SelectablePill(
                            text = if (sec == 0) "제한 없음" else "${sec}초",
                            selected = draft.questionTimeLimitSeconds == sec,
                            selectedColor = SumikkoPink,
                            selectedBorder = SumikkoPinkAccent,
                            onClick = { draft = draft.copy(questionTimeLimitSeconds = sec) }
                        )
                    }
                }
            }

            // 오답 처리 방식
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(text = "틀렸을 때 동작", style = MaterialTheme.typography.labelLarge)
                WrongAnswerMode.entries.forEach { mode ->
                    val selected = draft.wrongAnswerMode == mode
                    Surface(
                        onClick = { draft = draft.copy(wrongAnswerMode = mode) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(16.dp),
                        color = if (selected) SumikkoMint else Color.White,
                        border = BorderStroke(
                            1.5.dp,
                            if (selected) SumikkoMintDark else SumikkoBorder
                        )
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                            Text(
                                text = mode.label,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                color = SumikkoBrown
                            )
                            Text(
                                text = mode.description,
                                fontSize = 12.sp,
                                color = SumikkoBrownLight
                            )
                        }
                    }
                }
            }

            // 사운드 효과 ON/OFF
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.5.dp, SumikkoBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "🔊 사운드 효과",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = SumikkoBrown
                        )
                        Text(
                            text = "버튼, 정답, 콤보, 오답 효과음을 재생해요",
                            fontSize = 12.sp,
                            color = SumikkoBrownLight
                        )
                    }
                    Switch(
                        checked = draft.soundEnabled,
                        onCheckedChange = { draft = draft.copy(soundEnabled = it) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color.White,
                            checkedTrackColor = palette.primaryButton
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Apply button
            Button(
                onClick = { onApply(draft.normalized()) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = palette.primaryButton,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = applyButtonText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }

            if (onToggleDeveloperMode != null) {
                HorizontalDivider(color = SumikkoBorder)
                OutlinedButton(
                    onClick = {
                        if (developerMode) {
                            onToggleDeveloperMode(false)
                        } else {
                            passwordInput = ""
                            passwordError = false
                            showDevPasswordDialog = true
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(
                        1.5.dp,
                        if (developerMode) SumikkoMintDark else SumikkoBorder
                    ),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = if (developerMode) SumikkoLavender else Color.White,
                        contentColor = SumikkoBrown
                    )
                ) {
                    Text(
                        text = if (developerMode) {
                            "🛠 개발자 모드 ON (모든 캐릭터·아이템 열림 · 누르면 끄기)"
                        } else {
                            "🛠 개발자 모드 (비밀번호 입력)"
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (onResetAllData != null) {
                if (onToggleDeveloperMode == null) {
                    HorizontalDivider(color = SumikkoBorder)
                }
                OutlinedButton(
                    onClick = { showResetConfirmDialog = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(46.dp),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.5.dp, SumikkoError.copy(alpha = 0.7f)),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = SumikkoPink.copy(alpha = 0.35f),
                        contentColor = SumikkoError
                    )
                ) {
                    Text(
                        text = "🗑 전체 데이터 초기화 (코인 · 해금 · 기록)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
        }
    }

    if (showResetConfirmDialog && onResetAllData != null) {
        AlertDialog(
            onDismissRequest = { showResetConfirmDialog = false },
            title = { Text("정말 모두 초기화할까요?", fontWeight = FontWeight.ExtraBold) },
            text = {
                Text("보유 코인, 해금한 캐릭터, 구매한 꾸미기 아이템, 학습 기록이 모두 삭제되고 처음 상태로 돌아갑니다.")
            },
            confirmButton = {
                TextButton(onClick = {
                    showResetConfirmDialog = false
                    onResetAllData()
                    onDismiss()
                }) {
                    Text("초기화", color = SumikkoError, fontWeight = FontWeight.ExtraBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetConfirmDialog = false }) {
                    Text("취소", color = SumikkoBrownLight)
                }
            },
            containerColor = Color.White
        )
    }

    if (showDevPasswordDialog && onToggleDeveloperMode != null) {
        AlertDialog(
            onDismissRequest = { showDevPasswordDialog = false },
            title = { Text("🛠 개발자 모드 비밀번호", fontWeight = FontWeight.ExtraBold) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("비밀번호를 입력하면 모든 캐릭터와 꾸미기 아이템을 자유롭게 확인할 수 있어요.")
                    OutlinedTextField(
                        value = passwordInput,
                        onValueChange = {
                            passwordInput = it.filter { ch -> ch.isDigit() }.take(8)
                            passwordError = false
                        },
                        singleLine = true,
                        label = { Text("비밀번호") },
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                        isError = passwordError
                    )
                    if (passwordError) {
                        Text(
                            text = "비밀번호가 일치하지 않아요.",
                            color = SumikkoError,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (passwordInput == "8080") {
                        showDevPasswordDialog = false
                        onToggleDeveloperMode(true)
                    } else {
                        passwordError = true
                    }
                }) {
                    Text("확인", color = SumikkoMintDark, fontWeight = FontWeight.ExtraBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDevPasswordDialog = false }) {
                    Text("취소", color = SumikkoBrownLight)
                }
            },
            containerColor = Color.White
        )
    }
}

@Composable
private fun SectionHeader(title: String) {
    val palette = LocalAppPalette.current
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontSize = 17.sp,
        color = palette.textPrimary
    )
}

@Composable
private fun SelectablePill(
    text: String,
    selected: Boolean,
    selectedColor: Color,
    selectedBorder: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalAppPalette.current
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = if (selected) selectedColor else Color.White,
        border = BorderStroke(1.5.dp, if (selected) selectedBorder else palette.border)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 9.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = text,
                fontSize = 12.sp,
                fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.Medium,
                color = palette.textPrimary,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun StepperButton(
    text: String,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val palette = LocalAppPalette.current
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = CircleShape,
        color = if (enabled) palette.cardSoftBg else palette.cardSoftBg.copy(alpha = 0.4f),
        border = BorderStroke(1.5.dp, palette.border),
        modifier = Modifier.size(32.dp)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = text,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = if (enabled) palette.textPrimary else palette.textPrimary.copy(alpha = 0.35f)
            )
        }
    }
}
