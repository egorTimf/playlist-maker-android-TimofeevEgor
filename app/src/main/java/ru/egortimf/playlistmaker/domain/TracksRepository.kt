package ru.egortimf.playlistmaker.domain

internal interface TracksRepository {
    suspend fun searchTracks(expression: String): List<Track>
}
