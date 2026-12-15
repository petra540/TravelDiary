package com.example.traveldiary

data class Trip(
    val id: Int,
    val title: String,
    val date: String,
    val description: String,
    val image: Int,
    val rating: Int
)

val trips = listOf(
    Trip(
        1,
        "Åre, Sweden",
        "February 2026",
        "A Scandinavian winter escape.",
        R.drawable.are,
        5
    ),
    Trip(
        2,
        "Gerlitzen, Austria",
        "February 2025",
        "Above the clouds in the Austrian Alps.",
        R.drawable.gerlitzen,
        5
    ),
    Trip(
        3,
        "Rome & Vatican",
        "July 2024",
        "A journey through history.",
        R.drawable.rim,
        5
    ),
    Trip(
        4,
        "Žaborić, Croatia",
        "July 2026",
        "Slow summer days by the sea.",
        R.drawable.zaboric,
        5
    ),
    Trip(
        5,
        "Malta",
        "December 2025",
        "A little Mediterranean escape.",
        R.drawable.malta,
        5
    )
)