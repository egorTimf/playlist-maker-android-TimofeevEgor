package ru.egortimf.playlistmaker.data.dto

internal data class TrackDto(
    val id: Int,
    val trackName: String,
    val artistName: String,
    val trackTimeMillis: Long
)
