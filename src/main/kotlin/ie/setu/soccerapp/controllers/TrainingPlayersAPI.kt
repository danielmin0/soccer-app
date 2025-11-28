package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.TrainingPlayers
import ie.setu.soccerapp.persistence.Serializer

class TrainingPlayersAPI(private val serializer: Serializer? = null) {

    private var trainingPlayers = ArrayList<TrainingPlayers>()

    fun add(trainingPlayer: TrainingPlayers): Boolean {

        // simple check so time is not negative
        if (trainingPlayer.timeAttended < 0) {
            println("Time attended cannot be negative.")
            return false
        }

        val added = trainingPlayers.add(trainingPlayer)

        if (!added) {
            println("Could not add the record.")
        }

        return added
    }

    fun listAllTrainingPlayers(): String {
        return if (trainingPlayers.isEmpty()) {
            "No training attendance records stored"
        } else {
            var list = ""
            for (i in trainingPlayers.indices) {
                list += "$i: ${trainingPlayers[i]}\n"
            }
            list
        }
    }

    fun generateTrainingReports(): String {

        if (trainingPlayers.isEmpty()) {
            return "No training attendance data available.\n"
        }

        var reports = ""

        val sessionIds = trainingPlayers.map { it.sessionId }.distinct()

        // go through every session
        for (sessionId in sessionIds) {
            var numPlayers = 0
            var numInjured = 0
            var totalTime = 0.0
            var lowCount = 0
            var midCount = 0
            var highCount = 0

            for (record in trainingPlayers) {
                if (record.sessionId == sessionId) {
                    numPlayers++
                    if (record.isInjured) {
                        numInjured++
                    }
                    totalTime += record.timeAttended

                    val level = record.participationLevel.lowercase()
                    if (level == "low") lowCount++
                    if (level == "mid") midCount++
                    if (level == "high") highCount++
                }
            }

            val avgAttendance =
                if (numPlayers > 0) totalTime / numPlayers else 0.0

            reports += "Session $sessionId: " +
                    "Players=$numPlayers, Injured=$numInjured, " +
                    "AvgTime=$avgAttendance hrs, " +
                    "Participation -> Low[$lowCount], Mid[$midCount], High[$highCount]\n"
        }

        return reports
    }

    @Throws(Exception::class)
    fun load() {
        if (serializer == null) {
            return
        }

        @Suppress("UNCHECKED_CAST")
        val loaded = serializer.read() as? ArrayList<TrainingPlayers>
        if (loaded != null) {
            trainingPlayers = loaded
        }
    }

    @Throws(Exception::class)
    fun store() {
        serializer?.write(trainingPlayers)
    }
}
