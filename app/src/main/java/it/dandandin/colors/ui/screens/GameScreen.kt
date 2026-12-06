package it.dandandin.colors.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import it.dandandin.colors.ui.icons.HelpOutlineIcon
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import android.media.AudioAttributes
import android.media.SoundPool
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import it.dandandin.colors.R
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import it.dandandin.colors.data.ColorEntry
import it.dandandin.colors.data.GameMode
import it.dandandin.colors.data.RubySegment
import it.dandandin.colors.data.colorsData
import it.dandandin.colors.data.metallicBrush
import it.dandandin.colors.data.toColor
import it.dandandin.colors.ui.GameViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameScreen(navController: NavController, viewModel: GameViewModel) {
    val state by viewModel.state.collectAsState()
    val currentColor = colorsData[state.currentColorIndex]
    val selectedChoiceIndex = state.selectedChoiceIndex
    val feedbackAnnouncement = selectedChoiceIndex?.let {
        val message = if (state.choices[it] == state.currentColorIndex) {
            R.string.quiz_correct_answer
        } else {
            R.string.quiz_wrong_answer
        }
        stringResource(message, state.mode.answerLabel(currentColor))
    }
    val haptic = LocalHapticFeedback.current
    val context = LocalContext.current
    val audioPlayer = remember(context) { ColorAudioPlayer(context) }
    DisposableEffect(audioPlayer) {
        onDispose { audioPlayer.release() }
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigate("home") {
                            popUpTo("home") { inclusive = true }
                        }
                    }) {
                        Icon(Icons.Outlined.Home, contentDescription = stringResource(R.string.cd_home))
                    }
                },
                title = {
                    Text(
                        text = if (state.streak > 0) "${state.streak} ×" else "—",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                },
                actions = {
                    IconButton(onClick = { navController.navigate("howto") }) {
                        Icon(HelpOutlineIcon, contentDescription = stringResource(R.string.cd_help))
                    }
                },
            )
        },
    ) { padding ->
        val colorBoard: @Composable (Modifier) -> Unit = { modifier ->
            Box(
                modifier = modifier.semantics {
                    liveRegion = LiveRegionMode.Polite
                    if (feedbackAnnouncement != null) contentDescription = feedbackAnnouncement
                },
                contentAlignment = Alignment.Center,
            ) {
                ColorBoard(entry = currentColor)
            }
        }
        val answers: @Composable (Modifier) -> Unit = { modifier ->
            Column(
                modifier = modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                state.choices.forEachIndexed { i, colorIndex ->
                    val feedback = when {
                        selectedChoiceIndex == null -> null
                        colorIndex == state.currentColorIndex -> AnswerFeedback.Correct
                        i == selectedChoiceIndex -> AnswerFeedback.Incorrect
                        else -> null
                    }
                    AnswerButton(
                        entry = colorsData[colorIndex],
                        mode = state.mode,
                        feedback = feedback,
                        enabled = selectedChoiceIndex == null,
                        onClick = {
                            audioPlayer.play(colorsData[colorIndex].audioRes)
                            val isCorrect = state.choices[i] == state.currentColorIndex
                            haptic.performHapticFeedback(
                                if (isCorrect) HapticFeedbackType.TextHandleMove
                                else HapticFeedbackType.LongPress
                            )
                            viewModel.checkAnswer(i)
                        },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
        ) {
            // Schermi larghi e bassi (es. Android Auto, telefono in orizzontale):
            // colore a sinistra, risposte a destra.
            if (maxWidth > maxHeight * 1.2f) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 4.dp, bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    colorBoard(Modifier.weight(1f).fillMaxHeight())
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .widthIn(max = 480.dp)
                            .fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        answers(Modifier.weight(1f).fillMaxWidth())
                        Spacer(Modifier.height(8.dp))
                        ModeChips(
                            current = state.mode,
                            onSelect = viewModel::setMode,
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 4.dp, bottom = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    colorBoard(Modifier.widthIn(max = 480.dp).fillMaxWidth().weight(1f))
                    Spacer(Modifier.height(16.dp))
                    answers(Modifier.weight(1.5f).widthIn(max = 480.dp).fillMaxWidth())
                    Spacer(Modifier.height(12.dp))
                    ModeChips(
                        current = state.mode,
                        onSelect = viewModel::setMode,
                        modifier = Modifier.widthIn(max = 480.dp).fillMaxWidth(),
                    )
                }
            }
        }
    }
}

private enum class AnswerFeedback {
    Correct,
    Incorrect,
}

private fun GameMode.answerLabel(entry: ColorEntry): String = when (this) {
    GameMode.Romaji -> entry.romaji
    GameMode.Kana -> entry.reading
    GameMode.Furigana, GameMode.Kanji -> entry.kanji
}

@Composable
fun ColorBoard(entry: ColorEntry) {
    val isDark = isSystemInDarkTheme()
    val borderColor = if (isDark) Color(0x1AFFFFFF) else Color(0x1A000000)
    val brush = entry.metallicBrush()
    val shape = RoundedCornerShape(16.dp)

    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .aspectRatio(3f / 2f, matchHeightConstraintsFirst = true)
            .clip(shape)
            .then(
                if (brush != null) Modifier.background(brush)
                else Modifier.background(entry.toColor())
            )
            .border(1.dp, borderColor, shape),
    )
}

@Composable
private fun AnswerButton(
    entry: ColorEntry,
    mode: GameMode,
    feedback: AnswerFeedback?,
    enabled: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = when (feedback) {
        AnswerFeedback.Correct -> {
            val isDark = isSystemInDarkTheme()
            ButtonDefaults.filledTonalButtonColors(
                disabledContainerColor = if (isDark) Color(0xFF9CE2AD) else Color(0xFF186A3B),
                disabledContentColor = if (isDark) Color(0xFF082D16) else Color.White,
            )
        }
        AnswerFeedback.Incorrect -> ButtonDefaults.filledTonalButtonColors(
            disabledContainerColor = MaterialTheme.colorScheme.error,
            disabledContentColor = MaterialTheme.colorScheme.onError,
        )
        null -> ButtonDefaults.filledTonalButtonColors()
    }

    FilledTonalButton(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = colors,
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
    ) {
        val fontSize = when (mode) {
            GameMode.Romaji                      -> 18.sp
            GameMode.Kana                        -> 20.sp
            GameMode.Furigana, GameMode.Kanji    -> 22.sp
        }
        val fontWeight = if (mode == GameMode.Kanji || mode == GameMode.Furigana) {
            FontWeight.SemiBold
        } else {
            FontWeight.Medium
        }
        if (mode == GameMode.Furigana) {
            FuriganaText(
                segments = entry.furigana,
                fontSize = fontSize,
                fontWeight = fontWeight,
                spokenText = entry.kanji,
            )
        } else {
            Text(
                text = mode.answerLabel(entry),
                fontSize = fontSize,
                fontWeight = fontWeight,
                lineHeight = fontSize * 1.4f,
            )
        }
        if (feedback != null) {
            Spacer(Modifier.width(8.dp))
            Icon(
                imageVector = if (feedback == AnswerFeedback.Correct) Icons.Outlined.Check else Icons.Outlined.Close,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
            )
        }
    }
}

/** Scrittura con kanji e lettura in piccolo sopra ogni kanji. */
@Composable
private fun FuriganaText(
    segments: List<RubySegment>,
    fontSize: TextUnit,
    fontWeight: FontWeight,
    spokenText: String,
    rubyScale: Float = 0.5f,
) {
    val rubySize = fontSize * rubyScale
    Row(
        verticalAlignment = Alignment.Bottom,
        modifier = Modifier.clearAndSetSemantics { contentDescription = spokenText },
    ) {
        segments.forEach { segment ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Riga vuota anche sui kana, così tutte le basi restano allineate.
                Text(
                    text = segment.reading.orEmpty(),
                    fontSize = rubySize,
                    lineHeight = rubySize * 1.2f,
                    fontWeight = FontWeight.Normal,
                    maxLines = 1,
                )
                Text(
                    text = segment.base,
                    fontSize = fontSize,
                    fontWeight = fontWeight,
                    lineHeight = fontSize * 1.2f,
                )
            }
        }
    }
}

@Composable
fun ModeChips(
    current: GameMode,
    onSelect: (GameMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .horizontalScroll(rememberScrollState())
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
    ) {
        // I nomi sono scritti come la modalità selezionata mostra le risposte.
        // Altezza fissa: con le furigana l'etichetta è più alta e la riga non deve saltare.
        GameMode.entries.forEach { mode ->
            FilterChip(
                selected = mode == current,
                onClick = { onSelect(mode) },
                label = {
                    if (current == GameMode.Furigana) {
                        FuriganaText(
                            segments = mode.furigana,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Medium,
                            spokenText = mode.romaji,
                            rubyScale = 0.6f,
                        )
                    } else {
                        Text(
                            text = mode.labelIn(current),
                            modifier = Modifier.clearAndSetSemantics { contentDescription = mode.romaji },
                        )
                    }
                },
                modifier = Modifier.height(44.dp),
            )
        }
    }
}

/**
 * Precarica tutte le pronunce in un SoundPool: la riproduzione al tap non
 * blocca il thread UI (MediaPlayer.create decodificava in modo sincrono).
 */
private class ColorAudioPlayer(context: android.content.Context) {
    private val soundPool = SoundPool.Builder()
        .setMaxStreams(1)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                .build()
        )
        .build()
    private val soundIds: Map<Int, Int> = colorsData.associate { entry ->
        entry.audioRes to soundPool.load(context, entry.audioRes, 1)
    }
    private var streamId = 0

    fun play(audioRes: Int) {
        val soundId = soundIds[audioRes] ?: return
        if (streamId != 0) soundPool.stop(streamId)
        streamId = soundPool.play(soundId, 1f, 1f, 1, 0, 1f)
    }

    fun release() {
        soundPool.release()
    }
}
