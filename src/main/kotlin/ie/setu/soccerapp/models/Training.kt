package ie.setu.soccerapp.models

data class Training(
    var sessionId: Int = 0,
    var duration: Double,
    var date: String,
    var coach: String,
    var areaFocus: String,
    var location: String
)

