package com.goldsanchez.apuestatotal.ui

import com.goldsanchez.apuestatotal.domain.model.Bet
import com.goldsanchez.apuestatotal.domain.model.BetEvent
import com.goldsanchez.apuestatotal.domain.model.BetStatus
import com.goldsanchez.apuestatotal.domain.model.Odds
import com.goldsanchez.apuestatotal.domain.usecase.DeleteAllBetsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.GetBetsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.GetEventsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.PlaceBetUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.any
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import org.mockito.kotlin.whenever

@OptIn(ExperimentalCoroutinesApi::class)
class BetViewModelTest {

    private lateinit var viewModel: BetViewModel

    // Usamos mock() de mockito-kotlin
    private val getEventsUseCase: GetEventsUseCase = mock()
    private val getBetsUseCase: GetBetsUseCase = mock()
    private val placeBetUseCase: PlaceBetUseCase = mock()
    private val deleteAllBetsUseCase: DeleteAllBetsUseCase = mock()

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        whenever(getBetsUseCase.invoke()).thenReturn(flowOf(emptyList()))
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadEvents should update state with events when initialized`() = runTest {
        // Given
        val mockEvents = listOf(
            BetEvent("1", "Liga", "Local", "Visita", "12:00", Odds(1.5, 3.0, 4.0))
        )
        whenever(getEventsUseCase.invoke()).thenReturn(mockEvents)

        // When
        viewModel = BetViewModel(getEventsUseCase, getBetsUseCase, placeBetUseCase, deleteAllBetsUseCase)
        advanceUntilIdle()

        // Then
        assertEquals(mockEvents, viewModel.events.value)
        assertEquals(false, viewModel.isLoading.value)
        verify(getEventsUseCase).invoke()
    }

    @Test
    fun `loadBets should update state with stored bets when initialized`() = runTest {
        // Given
        val mockBets = listOf(
            Bet(1, "1", "Local", "Visita", "1", 1.5, BetStatus.PENDING)
        )
        whenever(getBetsUseCase.invoke()).thenReturn(flowOf(mockBets))

        // When
        viewModel = BetViewModel(getEventsUseCase, getBetsUseCase, placeBetUseCase, deleteAllBetsUseCase)
        advanceUntilIdle()

        // Then
        assertEquals(mockBets, viewModel.bets.value)
        verify(getBetsUseCase).invoke()
    }

    @Test
    fun `placeBet should call use case to save the bet`() = runTest {
        // Given
        val event = BetEvent("1", "Liga", "Local", "Visita", "12:00", Odds(1.5, 3.0, 4.0))
        viewModel = BetViewModel(getEventsUseCase, getBetsUseCase, placeBetUseCase, deleteAllBetsUseCase)

        // When
        viewModel.placeBet(event, "1", 1.5)
        advanceUntilIdle()

        // Then
        verify(placeBetUseCase).invoke(any())
    }

    @Test
    fun `clearBets should call use case to delete all bets`() = runTest {
        // Given
        viewModel = BetViewModel(getEventsUseCase, getBetsUseCase, placeBetUseCase, deleteAllBetsUseCase)

        // When
        viewModel.clearBets()
        advanceUntilIdle()

        // Then
        verify(deleteAllBetsUseCase).invoke()
    }
}
