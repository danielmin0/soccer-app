package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.Training

class TrainingAPI {

    private var trainingSessions = ArrayList<Training>()

    fun add(training: Training): Boolean {
        return trainingSessions.add(training)
    }

    fun listAllTrainings(): String {
        return if (trainingSessions.isEmpty()) {
            "No training sessions stored"
        } else {
            var list = ""
            for (i in trainingSessions.indices) {
                list += "${i}: ${trainingSessions[i]}\n"
            }
            list
        }
    }
}
