package ie.setu.soccerapp.models

data class TrainingPlayers(
    var id: Int = 0,
    var playerId: Int,
    var sessionId: Int,
    var timeAttended: Double,
    var isInjured: Boolean,
    var participationLevel: String
)
