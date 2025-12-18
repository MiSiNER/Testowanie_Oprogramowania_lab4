package com.example.personaldataapp.ui

sealed class Route(val path: String, val label: String) {
    data object Home : Route("home", "Home")
    data object Add : Route("add", "Dodaj")
    data object List : Route("list", "Lista")
    data object Delete : Route("delete", "Usuń")
}