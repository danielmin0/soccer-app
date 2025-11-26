package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.TrainingPlayers

//Create class to store training-player records - Each record links a player to a training session

class TrainingPlayersAPI {

    // List to store all training-player records
    private var trainingPlayers = ArrayList<TrainingPlayers>()

    // Add a new training-player record - Returns true if it was added

    fun add(trainingPlayer: TrainingPlayers): Boolean {

        // simple check so time is not negative
        if (trainingPlayer.timeAttended < 0) {
            println("Time attended cannot be negative.")
            return false
        }

        println("Adding record for player ${trainingPlayer.playerId} in session ${trainingPlayer.sessionId}")
        val added = trainingPlayers.add(trainingPlayer)

        if (!added) {
            println("Could not add the record.")
        }

        return added
    }

    // List all training-player records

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

    // Create a report for each session
    fun generateTrainingReports(): String {

        if (trainingPlayers.isEmpty()) {
            return "No training attendance data available.\n"
        }

        var reports = ""

        // get all session ids without duplicates
        val sessionIds = trainingPlayers.map { it.sessionId }.distinct()

        // go through every session
        for (sessionId in sessionIds) {
            var numPlayers = 0
            var numInjured = 0
            var totalTime = 0.0
            var lowCount = 0
            var midCount = 0
            var highCount = 0

            // look at every record for this session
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

            val avgAttendance = if (numPlayers > 0) totalTime / numPlayers else 0.0

            reports += "Session $sessionId: " +
                    "Players=$numPlayers, Injured=$numInjured, " +
                    "AvgTime=$avgAttendance hrs, " +
                    "Participation -> Low[$lowCount], Mid[$midCount], High[$highCount]\n"
        }

        return reports
    }
}