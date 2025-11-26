package ie.setu.soccerapp.utils

// allowed player positions
val validPositions = listOf("GK", "DEF", "MID", "FWD")

fun isValidPosition(position: String): Boolean {
    return validPositions.contains(position.uppercase())
}

// allowed participation levels
val validParticipation = listOf("low", "mid", "high")

fun isValidParticipation(level: String): Boolean {
    return validParticipation.contains(level.lowercase())
}
