package com.goldsanchez.apuestatotal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.goldsanchez.apuestatotal.R
import com.goldsanchez.apuestatotal.domain.model.BetEvent
import com.goldsanchez.apuestatotal.domain.model.Odds
import com.goldsanchez.apuestatotal.ui.BetUiEvent
import com.goldsanchez.apuestatotal.ui.BetViewModel
import com.goldsanchez.apuestatotal.ui.theme.*
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: BetViewModel) {
    val events by viewModel.events.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    LaunchedEffect(key1 = true) {
        viewModel.uiEvent.collectLatest { event ->
            when (event) {
                is BetUiEvent.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(
                        context.getString(
                            R.string.bet_placed_msg,
                            event.event.homeTeam,
                            event.event.awayTeam,
                            event.selection
                        )
                    )
                }
                is BetUiEvent.AllBetsCleared -> {
                    snackbarHostState.showSnackbar(context.getString(R.string.all_bets_cleared))
                }
            }
        }
    }

    HomeContent(
        events = events,
        isLoading = isLoading,
        snackbarHostState = snackbarHostState,
        onBetClick = { event, selection, odd -> 
            viewModel.placeBet(event, selection, odd) 
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeContent(
    events: List<BetEvent>,
    isLoading: Boolean,
    snackbarHostState: SnackbarHostState,
    onBetClick: (BetEvent, String, Double) -> Unit
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(stringResource(R.string.betday_lite), fontWeight = FontWeight.Bold) }
            )
        },
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState) { data ->
                Snackbar(
                    modifier = Modifier.padding(12.dp),
                    containerColor = MaterialTheme.colorScheme.onBackground,
                    contentColor = MaterialTheme.colorScheme.background,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = SuccessGreen
                        )
                        Spacer(Modifier.width(12.dp))
                        Text(data.visuals.message, fontWeight = FontWeight.Medium)
                    }
                }
            }
        }
    ) { padding ->
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(events) { event ->
                    EventCard(event) { selection, odd ->
                        onBetClick(event, selection, odd)
                    }
                }
            }
        }
    }
}

@Composable
fun EventCard(event: BetEvent, onBetClick: (String, Double) -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = event.league, 
                    style = MaterialTheme.typography.labelMedium, 
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = event.startTime, 
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold, 
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.vs_label, event.homeTeam, event.awayTeam),
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                val label1 = stringResource(R.string.label_1)
                val labelX = stringResource(R.string.label_x)
                val label2 = stringResource(R.string.label_2)
                
                BetButton(label1, event.odds.homeWin, Modifier.weight(1f)) { onBetClick(label1, event.odds.homeWin) }
                BetButton(labelX, event.odds.draw, Modifier.weight(1f)) { onBetClick(labelX, event.odds.draw) }
                BetButton(label2, event.odds.awayWin, Modifier.weight(1f)) { onBetClick(label2, event.odds.awayWin) }
            }
        }
    }
}

@Composable
fun BetButton(label: String, odd: Double, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        shape = MaterialTheme.shapes.medium,
        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary),
        border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = label, fontWeight = FontWeight.Bold)
            Text(text = odd.toString(), fontSize = 12.sp)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val mockEvents = listOf(
        BetEvent("1", "La Liga", "Real Madrid", "Barcelona", "14:00", Odds(1.9, 3.4, 3.8)),
        BetEvent("2", "Premier League", "Man City", "Liverpool", "16:30", Odds(2.1, 3.2, 3.5))
    )
    ApuestatotalTheme {
        HomeContent(
            events = mockEvents,
            isLoading = false,
            snackbarHostState = SnackbarHostState(),
            onBetClick = { _, _, _ -> }
        )
    }
}
