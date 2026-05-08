package com.example.dessertclicker.data
import com.example.dessertclicker.R
import com.example.dessertclicker.model.Dessert

object Datasource {
    val dessertList = listOf(
        Dessert(R.drawable.cupcake, 5, 0),
        Dessert(R.drawable.donut, 10, 5),
        Dessert(R.drawable.candy, 15, 20),
        Dessert(R.drawable.marshmallow, 20, 50),
        Dessert(R.drawable.nougat, 25, 100),
        Dessert(R.drawable.lollipop, 30, 150)
    )
}