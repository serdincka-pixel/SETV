package com.ipvio.stream

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

/**
 * T-221: tells the home header (and the browse header) that the update card is shown at the top right, so they keep
 * room for it just like for the genre card ([MetaBadge]). Written by [RefreshBadgeHost].
 */
object TopBadgeState {
    var refreshShown by mutableStateOf(false)
}

/**
 * The one card at the top right (mounted in MainActivity, never in the player or on the add screen): while the shown
 * playlist is being updated, and for a few seconds after it finished or failed, the update card; otherwise the genre
 * detection card [MetaBadge]. The two never overlap.
 */
@Composable
fun RefreshBadgeHost(modifier: Modifier = Modifier) {
    val running = RefreshBadgeLogic.running(PlaylistStore.loading, PlaylistStore.heavy, PlaylistStore.channels.isNotEmpty())
    var seenRunning by remember { mutableStateOf(false) }
    var after by remember { mutableStateOf(RefreshBadgeLogic.State.HIDDEN) }
    LaunchedEffect(running) {
        if (running) {
            seenRunning = true
            after = RefreshBadgeLogic.State.HIDDEN
        } else if (seenRunning) {
            seenRunning = false
            after = RefreshBadgeLogic.result(PlaylistStore.refreshError)
            delay(RefreshBadgeLogic.RESULT_SHOWN_MS)
            after = RefreshBadgeLogic.State.HIDDEN
        }
    }
    val state = RefreshBadgeLogic.state(running, after)
    val visible = state != RefreshBadgeLogic.State.HIDDEN
    SideEffect { TopBadgeState.refreshShown = visible }
    DisposableEffect(Unit) { onDispose { TopBadgeState.refreshShown = false } }

    Box(modifier) {
        RefreshBadge(state, Modifier.align(Alignment.TopEnd))
        if (!visible) MetaBadge(Modifier.align(Alignment.TopEnd))
    }
}

/** Small calm status card: ring or icon, title and one line of detail. Same size and surface as [MetaBadge]. */
@Composable
private fun RefreshBadge(state: RefreshBadgeLogic.State, modifier: Modifier = Modifier) {
    val moving = Look.motion > 0
    // Keep the last content while the card fades out, so it does not turn blank during the exit animation
    var last by remember { mutableStateOf(RefreshBadgeLogic.State.RUNNING) }
    LaunchedEffect(state) { if (state != RefreshBadgeLogic.State.HIDDEN) last = state }
    AnimatedVisibility(
        state != RefreshBadgeLogic.State.HIDDEN, modifier,
        enter = fadeIn(tween(if (moving) 300 else 0)), exit = fadeOut(tween(if (moving) 450 else 0))
    ) {
        val shown = if (state == RefreshBadgeLogic.State.HIDDEN) last else state
        val shape = RoundedCornerShape(DS.RadiusM)
        val mark = AccentMark
        val fraction = if (shown == RefreshBadgeLogic.State.RUNNING)
            ReloadStatusLogic.fraction(PlaylistStore.totalBytes, PlaylistStore.bytesRead, PlaylistStore.downloadDone) else null
        val frac by animateFloatAsState(fraction ?: 0f, tween(if (moving) 500 else 0), label = "refreshFrac")
        Row(
            Modifier.width(MetaBadgeWidth).clip(shape)
                .background(Surf.copy(alpha = 0.92f))
                .border(1.dp, Color.White.copy(alpha = 0.08f), shape)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(Modifier.size(22.dp), contentAlignment = Alignment.Center) {
                when (shown) {
                    RefreshBadgeLogic.State.RUNNING ->
                        if (fraction != null) Canvas(Modifier.size(22.dp)) {
                            val w = 2.5.dp.toPx()
                            val tl = Offset(w / 2, w / 2)
                            val sz = Size(size.width - w, size.height - w)
                            drawArc(Color.White.copy(alpha = 0.10f), 0f, 360f, false, tl, sz, style = Stroke(w))
                            drawArc(mark, -90f, 360f * frac, false, tl, sz, style = Stroke(w, cap = StrokeCap.Round))
                        } else Spinner(mark, Modifier.size(22.dp))
                    RefreshBadgeLogic.State.DONE -> AppIcon(AIcon.Check, DS.Success, size = 20.dp)
                    RefreshBadgeLogic.State.FAILED -> AppIcon(AIcon.Warning, DS.Warning, size = 20.dp)
                    RefreshBadgeLogic.State.HIDDEN -> {}
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    Lang.tr(titleKey(shown)), color = Color.White.copy(alpha = 0.92f), fontSize = 15.sp,
                    fontWeight = FontWeight.Medium, maxLines = 1, overflow = TextOverflow.Ellipsis
                )
                val sub = statusLine(shown, fraction)
                if (sub.isNotEmpty()) Text(sub, color = Muted, fontSize = 15.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

/** German dictionary keys of the three states (translated in DictT221). */
private fun titleKey(state: RefreshBadgeLogic.State): String = when (state) {
    RefreshBadgeLogic.State.RUNNING -> "Playlist wird aktualisiert"
    RefreshBadgeLogic.State.DONE -> "Playlist aktualisiert"
    RefreshBadgeLogic.State.FAILED -> "Nicht aktualisiert"
    RefreshBadgeLogic.State.HIDDEN -> ""
}

/** Second line: percent and size (or the phase) while running, short confirmation or the error text afterwards. */
@Composable
private fun statusLine(state: RefreshBadgeLogic.State, fraction: Float?): String = when (state) {
    RefreshBadgeLogic.State.RUNNING -> when {
        fraction != null -> listOf(RefreshBadgeLogic.percent(fraction), if (PlaylistStore.bytesRead > 0) SettingsLogic.fmtBytes(PlaylistStore.bytesRead) else "")
            .filter { it.isNotEmpty() }.joinToString("  ·  ")
        PlaylistStore.phase.isNotBlank() -> Lang.tr(PlaylistStore.phase)
        else -> ""
    }
    RefreshBadgeLogic.State.DONE -> Lang.tr("Alles aktuell")
    RefreshBadgeLogic.State.FAILED -> PlaylistStore.refreshError.orEmpty()
    RefreshBadgeLogic.State.HIDDEN -> ""
}
