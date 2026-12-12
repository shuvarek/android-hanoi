package com.shuvarek.hanoi.ui

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.shuvarek.hanoi.R
import com.shuvarek.hanoi.game.HanoiState
import kotlinx.coroutines.launch

private const val DEFAULT_DISK_COUNT = 4
private const val MIN_DISK_COUNT = 3
private const val MAX_DISK_COUNT = 8

private val DiskColors = listOf(
    Color(0xFFE53935),
    Color(0xFFFB8C00),
    Color(0xFFFDD835),
    Color(0xFF43A047),
    Color(0xFF1E88E5),
    Color(0xFF8E24AA),
    Color(0xFF00897B),
    Color(0xFFD81B60),
)

@Composable
fun HanoiApp() {
    HanoiTheme {
        var state by remember { mutableStateOf(HanoiState.initial(DEFAULT_DISK_COUNT)) }
        var history by remember { mutableStateOf(emptyList<HanoiState>()) }
        var winDialogShown by remember { mutableStateOf(false) }
        val snackbarHostState = remember { SnackbarHostState() }
        val scope = rememberCoroutineScope()
        val invalidMoveMessage = stringResource(R.string.invalid_move)

        LaunchedEffect(state.isWon) {
            if (state.isWon) winDialogShown = true
        }

        fun newGame(diskCount: Int) {
            state = HanoiState.initial(diskCount)
            history = emptyList()
            winDialogShown = false
        }

        val onPegTap: (Int) -> Unit = { index ->
            val current = state
            if (!current.isWon) {
                when (val selected = current.selectedPeg) {
                    null -> if (current.pegs[index].isNotEmpty()) {
                        state = current.withSelection(index)
                    }
                    index -> state = current.withSelection(null)
                    else -> {
                        if (current.canMove(selected, index)) {
                            history = history + current
                            state = current.move(selected, index)
                        } else {
                            state = current.withSelection(null)
                            scope.launch { snackbarHostState.showSnackbar(invalidMoveMessage) }
                        }
                    }
                }
            }
        }

        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState()),
            ) {
                Spacer(Modifier.height(16.dp))
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineMedium,
                )
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = stringResource(R.string.moves_label, state.moves, state.minMoves),
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.weight(1f),
                    )
                    OutlinedButton(
                        onClick = {
                            history.lastOrNull()?.let { previous ->
                                history = history.dropLast(1)
                                state = previous
                            }
                        },
                        enabled = history.isNotEmpty(),
                    ) {
                        Text(stringResource(R.string.undo))
                    }
                    Spacer(Modifier.width(8.dp))
                    Button(onClick = { newGame(state.diskCount) }) {
                        Text(stringResource(R.string.new_game))
                    }
                }
                Spacer(Modifier.height(16.dp))
                Text(
                    text = stringResource(R.string.disk_count),
                    style = MaterialTheme.typography.titleSmall,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    (MIN_DISK_COUNT..MAX_DISK_COUNT).forEach { count ->
                        FilterChip(
                            selected = state.diskCount == count,
                            onClick = { if (!state.isWon || count != state.diskCount) newGame(count) },
                            label = { Text(count.toString()) },
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
                HanoiBoard(
                    state = state,
                    onPegTap = onPegTap,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(320.dp),
                )
                Spacer(Modifier.height(24.dp))
            }
        }

        if (winDialogShown && state.isWon) {
            AlertDialog(
                onDismissRequest = { winDialogShown = false },
                title = { Text(stringResource(R.string.win_title)) },
                text = {
                    Text(stringResource(R.string.win_text, state.moves, state.minMoves))
                },
                confirmButton = {
                    TextButton(onClick = { newGame(state.diskCount) }) {
                        Text(stringResource(R.string.new_game))
                    }
                },
                dismissButton = {
                    TextButton(onClick = { winDialogShown = false }) {
                        Text(stringResource(R.string.close))
                    }
                },
            )
        }
    }
}

@Composable
fun HanoiBoard(
    state: HanoiState,
    onPegTap: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        repeat(3) { index ->
            PegView(
                disks = state.pegs[index],
                diskCount = state.diskCount,
                isSelected = state.selectedPeg == index,
                onPegTap = { onPegTap(index) },
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )
        }
    }
}

@Composable
private fun PegView(
    disks: List<Int>,
    diskCount: Int,
    isSelected: Boolean,
    onPegTap: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) {
            MaterialTheme.colorScheme.primary
        } else {
            MaterialTheme.colorScheme.surfaceVariant
        },
        label = "pegBorder",
    )
    val rodColor = MaterialTheme.colorScheme.onSurfaceVariant
    val baseColor = MaterialTheme.colorScheme.onSurfaceVariant

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .border(2.dp, borderColor, RoundedCornerShape(16.dp))
            .clickable(onClick = onPegTap),
    ) {
        Canvas(modifier = Modifier.fillMaxSize().padding(12.dp)) {
            val w = size.width
            val h = size.height
            val baseHeight = h * 0.04f
            val rodWidth = w * 0.07f
            val rodHeight = h * 0.62f
            val baseTop = h - baseHeight
            val rodLeft = (w - rodWidth) / 2f

            drawRoundRect(
                color = baseColor,
                topLeft = Offset(0f, baseTop),
                size = Size(w, baseHeight),
                cornerRadius = CornerRadius(baseHeight / 2f),
            )
            drawRoundRect(
                color = rodColor,
                topLeft = Offset(rodLeft, baseTop - rodHeight),
                size = Size(rodWidth, rodHeight),
                cornerRadius = CornerRadius(rodWidth / 2f),
            )

            val diskHeight = rodHeight * 0.9f / diskCount
            disks.forEachIndexed { i, disk ->
                val fraction = if (diskCount > 1) (disk - 1).toFloat() / (diskCount - 1) else 0f
                val diskWidth = w * (0.35f + 0.6f * fraction)
                val color = DiskColors[(disk - 1).mod(DiskColors.size)]
                drawRoundRect(
                    color = color,
                    topLeft = Offset((w - diskWidth) / 2f, baseTop - (i + 1) * diskHeight),
                    size = Size(diskWidth, diskHeight * 0.85f),
                    cornerRadius = CornerRadius(diskHeight * 0.4f),
                )
            }
        }
    }
}
