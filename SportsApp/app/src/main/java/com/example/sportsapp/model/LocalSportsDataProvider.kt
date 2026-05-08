package com.example.sports.data

import com.example.sports.model.Sport

object LocalSportsDataProvider {
    fun getSportsData(): List<Sport> {
        return listOf(
            Sport(1, "Béisbol", "9 Entradas", "Deporte de conjunto jugado entre dos equipos de nueve jugadores cada uno.", 0),
            Sport(2, "Bádminton", "Volante", "Deporte de raqueta practicado en pista rectangular dividida por una red.", 0),
            Sport(3, "Básquetbol", "Drible", "Deporte de equipo, jugado entre dos conjuntos de cinco jugadores cada uno.", 0),
            Sport(4, "Fútbol", "Gol", "Deporte de equipo jugado entre dos conjuntos de once jugadores cada uno.", 0)
        )
    }
}