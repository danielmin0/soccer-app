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
}
