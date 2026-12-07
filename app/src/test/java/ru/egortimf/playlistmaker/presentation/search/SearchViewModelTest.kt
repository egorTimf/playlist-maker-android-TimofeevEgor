package ru.egortimf.playlistmaker.presentation.search

import java.io.IOException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import ru.egortimf.playlistmaker.domain.model.Track
import ru.egortimf.playlistmaker.domain.api.TracksRepository

@OptIn(ExperimentalCoroutinesApi::class)
class SearchViewModelTest {
    private val dispatcher = StandardTestDispatcher()
    private val track = Track(1, "Somebody to Love", "Queen", "4:56")

    @Before
    fun setUp() {
        Dispatchers.setMain(dispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun successiveRequestsCannotPublishStaleResults() = runTest {
        val viewModel = SearchViewModel(
            object : TracksRepository {
                override suspend fun loadTrackDetail(trackId: Int): Track? = null

                override suspend fun searchTracks(expression: String): List<Track> {
                    delay(1000)
                    return if (expression == "love") listOf(track) else emptyList()
                }
            }
        )
        viewModel.search("love")
        assertEquals(SearchState.Searching, viewModel.state.value)
        viewModel.search("unmatched")
        advanceUntilIdle()
        assertEquals(SearchState.Success(emptyList()), viewModel.state.value)

        viewModel.search("love")
        advanceUntilIdle()
        assertEquals(SearchState.Success(listOf(track)), viewModel.state.value)
    }

    @Test
    fun failureCanBeClearedBeforeRetry() = runTest {
        val viewModel = SearchViewModel(
            object : TracksRepository {
                override suspend fun loadTrackDetail(trackId: Int): Track? = null

                override suspend fun searchTracks(expression: String): List<Track> {
                    if (expression == "first") throw IOException()
                    return listOf(track)
                }
            }
        )
        viewModel.search("first")
        advanceUntilIdle()
        assertEquals(SearchState.Fail, viewModel.state.value)

        viewModel.clear()
        assertEquals(SearchState.Initial, viewModel.state.value)

        viewModel.search("again")
        advanceUntilIdle()
        assertEquals(SearchState.Success(listOf(track)), viewModel.state.value)
    }
}
