package com.example.sports.data

import com.example.sports.model.Sport

data class SportsUiState(
    val sportsList: List<Sport> = emptyList(),
    val currentSport: Sport = LocalSportsDataProvider.getSportsData()[0],
    val isShowingListPage: Boolean = true
)