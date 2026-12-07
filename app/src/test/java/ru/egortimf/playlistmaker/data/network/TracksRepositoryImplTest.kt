package ru.egortimf.playlistmaker.data.network

import java.io.IOException
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import ru.egortimf.playlistmaker.data.NetworkClient
import ru.egortimf.playlistmaker.data.dto.TrackDto
import ru.egortimf.playlistmaker.data.dto.TracksSearchResponse
import ru.egortimf.playlistmaker.domain.model.Track

class TracksRepositoryImplTest {
    @Test
    fun mapsNetworkResponseToDomainTrack() = runTest {
        val client = NetworkClient { request ->
            assertEquals("love", request.expression)
            TracksSearchResponse(200, listOf(TrackDto(1, "Love", "Artist", 61_250)))
        }
        val tracks = TracksRepositoryImpl(client).searchTracks(" love ")
        assertEquals(listOf(Track(1, "Love", "Artist", "01:01")), tracks)
    }

    @Test
    fun failedResponseDoesNotMasqueradeAsEmptyResult() = runTest {
        val client = NetworkClient { TracksSearchResponse(503, emptyList()) }
        val outcome = runCatching { TracksRepositoryImpl(client).searchTracks("love") }
        assertTrue(outcome.exceptionOrNull() is IOException)
    }
}
