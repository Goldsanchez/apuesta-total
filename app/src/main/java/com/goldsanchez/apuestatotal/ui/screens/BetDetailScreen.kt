package com.goldsanchez.apuestatotal.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.goldsanchez.apuestatotal.R
import com.goldsanchez.apuestatotal.domain.model.Bet
import com.goldsanchez.apuestatotal.domain.model.BetStatus
import com.goldsanchez.apuestatotal.ui.BetViewModel
import com.goldsanchez.apuestatotal.ui.theme.*

@Composable
fun BetDetailScreen(betId: Int, viewModel: BetViewModel, onBack: () -> Unit) {
    val bets by viewModel.bets.collectAsState()
    val bet = bets.find { it.id == betId }

    BetDetailContent(
        bet = bet,
        onBack = onBack
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BetDetailContent(
    bet: Bet?,
    onBack: () -> Unit
) {
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.bet_details), color = MaterialTheme.colorScheme.onBackground) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background),
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            Icons.Default.ArrowBack, 
                            contentDescription = stringResource(R.string.back),
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            )
        }
    ) { padding ->
        if (bet == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(stringResource(R.string.bet_not_found), color = MaterialTheme.colorScheme.onBackground)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = stringResource(R.string.event), 
                            style = MaterialTheme.typography.labelLarge, 
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            text = stringResource(R.string.vs_label, bet.homeTeam, bet.awayTeam),
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                        
                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 16.dp),
                            color = MaterialTheme.colorScheme.outlineVariant
                        )
                        
                        DetailRow(stringResource(R.string.selection), bet.selection)
                        DetailRow(stringResource(R.string.odds), bet.odd.toString())
                        DetailRow(stringResource(R.string.status), bet.status.name)
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        StatusLargeBadge(bet.status)
                    }
                }
            }
        }
    }
}

@Composable
fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(text = value, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurface)
    }
}

@Composable
fun StatusLargeBadge(status: BetStatus) {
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
        color = color,
        shape = MaterialTheme.shapes.medium
    ) {
        Text(
            text = stringResource(textResId),
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp),
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun BetDetailScreenPreview() {
    val mockBet = Bet(
        id = 1,
        eventId = "1",
        homeTeam = "Real Madrid",
        awayTeam = "Barcelona",
        selection = "1",
        odd = 1.9,
        status = BetStatus.WON
    )
    ApuestatotalTheme {
        BetDetailContent(
            bet = mockBet,
            onBack = {}
        )
    }
}
