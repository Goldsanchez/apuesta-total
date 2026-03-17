package com.goldsanchez.apuestatotal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.goldsanchez.apuestatotal.R
import com.goldsanchez.apuestatotal.domain.model.Bet
import com.goldsanchez.apuestatotal.domain.model.BetStatus
import com.goldsanchez.apuestatotal.ui.BetViewModel
import com.goldsanchez.apuestatotal.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(viewModel: BetViewModel, onBetClick: (Int) -> Unit) {
    val bets by viewModel.bets.collectAsState()

    ProfileContent(
        bets = bets,
        onClearClick = { viewModel.clearBets() },
        onBetClick = onBetClick
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileContent(
    bets: List<Bet>,
    onClearClick: () -> Unit,
    onBetClick: (Int) -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            CenterAlignedTopAppBar(
                title = { 
                    Text(
                        stringResource(R.string.my_bets), 
                        fontWeight = FontWeight.Bold, 
                        color = MaterialTheme.colorScheme.onBackground
                    ) 
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                actions = {
                    if (bets.isNotEmpty()) {
                        IconButton(onClick = onClearClick) {
                            Icon(
                                Icons.Default.Delete, 
                                contentDescription = stringResource(R.string.clear_all), 
                                tint = ErrorRed
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        if (bets.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text(
                    stringResource(R.string.no_bets_yet), 
                    style = MaterialTheme.typography.bodyLarge, 
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(bets) { bet ->
                    BetCard(bet) { onBetClick(bet.id) }
                }
            }
        }
    }
}

@Composable
fun BetCard(bet: Bet, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.vs_label, bet.homeTeam, bet.awayTeam),
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = stringResource(R.string.selection_label, bet.selection, bet.odd.toString()),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            StatusBadge(bet.status)
        }
    }
}

@Composable
fun StatusBadge(status: BetStatus) {
    val color = when (status) {
        BetStatus.PENDING -> PendingGray
        BetStatus.WON -> SuccessGreen
        BetStatus.LOST -> ErrorRed
    }
    
    val textResId = when (status) {
        BetStatus.PENDING -> R.string.status_pending
        BetStatus.WON -> R.string.status_won
        BetStatus.LOST -> R.string.status_lost
    }

    Surface(
        color = color.copy(alpha = 0.1f),
        shape = MaterialTheme.shapes.small,
        border = androidx.compose.foundation.BorderStroke(1.dp, color)
    ) {
        Text(
            text = stringResource(textResId),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = color
        )
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    val mockBets = listOf(
        Bet(1, "1", "Real Madrid", "Barcelona", "1", 1.9, BetStatus.WON),
        Bet(2, "2", "Man City", "Liverpool", "X", 3.2, BetStatus.PENDING),
        Bet(3, "3", "Bayern", "PSG", "2", 4.0, BetStatus.LOST)
    )
    ApuestatotalTheme {
        ProfileContent(
            bets = mockBets,
            onClearClick = {},
            onBetClick = {}
        )
    }
}
