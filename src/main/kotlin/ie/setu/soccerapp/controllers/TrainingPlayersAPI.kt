package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.TrainingPlayers

class TrainingPlayersAPI {

    private var trainingPlayers = ArrayList<TrainingPlayers>()

    fun add(trainingPlayer: TrainingPlayers): Boolean {
        return trainingPlayers.add(trainingPlayer)
    }

    fun listAllTrainingPlayers(): String {
        return if (trainingPlayers.isEmpty()) {
            "No training attendance records stored"
        } else {
            var list = ""
            for (i in trainingPlayers.indices) {
                list += "${i}: ${trainingPlayers[i]}\n"
            }
            list
        }
    }

    fun generateTrainingReports(): String {
        if (trainingPlayers.isEmpty()) return "No training attendance data available.\n"

        val reports = StringBuilder()
        val sessionGroups = trainingPlayers.groupBy { it.sessionId }

        for ((sessionId, players) in sessionGroups) {
            val numPlayers = players.size
            val numInjured = players.count { it.isInjured }
            val avgAttendance = players.map { it.timeAttended }.average()

            val lowCount = players.count { it.participationLevel.equals("low", true) }
            val midCount = players.count { it.participationLevel.equals("mid", true) }
            val highCount = players.count { it.participationLevel.equals("high", true) }

            reports.append(
                "Session $sessionId: " +
                        "Players=$numPlayers, Injured=$numInjured, " +
                        "AvgTime=$avgAttendance hrs, " +
                        "Participation -> Low[$lowCount], Mid[$midCount], High[$highCount]\n"
            )
        }
        return reports.toString()
    }
}

