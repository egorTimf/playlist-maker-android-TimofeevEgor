package ru.egortimf.playlistmaker.data

import kotlinx.coroutines.delay

internal data class TrackDto(val id: Int, val title: String, val artist: String, val duration: String)

internal fun interface TrackSource {
    suspend fun tracks(): List<TrackDto>
}

internal class DemoTrackSource : TrackSource {
    override suspend fun tracks(): List<TrackDto> {
        delay(3000)
        return tracks
    }

    private val tracks = listOf(
        TrackDto(1, "Smells Like Teen Spirit", "Nirvana", "5:01"),
        TrackDto(2, "Billie Jean", "Michael Jackson", "4:54"),
        TrackDto(3, "Stayin' Alive", "Bee Gees", "4:45"),
        TrackDto(4, "Whole Lotta Love", "Led Zeppelin", "5:34"),
        TrackDto(5, "Sweet Child O' Mine", "Guns N' Roses", "5:56"),
        TrackDto(6, "Bohemian Rhapsody", "Queen", "5:55"),
        TrackDto(7, "Somebody to Love", "Queen", "4:56"),
        TrackDto(8, "Can't Help Falling in Love", "Elvis Presley", "3:02"),
        TrackDto(9, "Come As You Are", "Nirvana", "3:39")
    )
}
