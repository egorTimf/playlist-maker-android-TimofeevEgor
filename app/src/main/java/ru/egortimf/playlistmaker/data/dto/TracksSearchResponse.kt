package ru.egortimf.playlistmaker.data.dto

internal class TracksSearchResponse(resultCode: Int, val results: List<TrackDto>) :
    BaseResponse(resultCode)
