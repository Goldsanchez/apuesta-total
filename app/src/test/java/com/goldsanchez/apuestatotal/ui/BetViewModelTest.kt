package com.goldsanchez.apuestatotal.ui

import com.goldsanchez.apuestatotal.domain.model.BetEvent
import com.goldsanchez.apuestatotal.domain.model.Odds
import com.goldsanchez.apuestatotal.domain.usecase.GetBetsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.GetEventsUseCase
import com.goldsanchez.apuestatotal.domain.usecase.PlaceBetUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.`when`
import org.mockito.Mockito.mock

@OptIn(ExperimentalCoroutinesApi::class)
class BetViewModelTest {

    private lateinit var viewModel: BetViewModel
    private val getEventsUseCase = mock(GetEventsUseCase::class.java)
    private val getBetsUseCase = mock(GetBetsUseCase::class.java)
    private val placeBetUseCase = mock(PlaceBetUseCase::class.java)
    
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        `when`(getBetsUseCase.invoke()).thenReturn(flowOf(emptyList()))
    }

    @Test
    fun `loadEvents updates events state`() = runTest {
        val mockEvents = listOf(
            BetEvent("1", "Liga", "Home", "Away", "12:00", Odds(1.0, 1.0, 1.0))
        )
        `when`(getEventsUseCase.invoke()).thenReturn(mockEvents)

        viewModel = BetViewModel(getEventsUseCase, getBetsUseCase, placeBetUseCase)
        
        advanceUntilIdle()
        
        assertEquals(mockEvents, viewModel.events.value)
        assertEquals(false, viewModel.isLoading.value)
    }
}
