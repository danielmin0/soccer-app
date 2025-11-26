package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.Training

// Create class to store training sessions and add and list them
class TrainingAPI {

    // list that holds all training sessions
    private var trainingSessions = ArrayList<Training>()

    //  Add a new training session to the list
    fun add(training: Training): Boolean {
        return trainingSessions.add(training)
    }

    //  List all training sessions.
    fun listAllTrainings(): String {
        return if (trainingSessions.isEmpty()) {
            "No training sessions stored"
        } else {
            var list = ""
            for (i in trainingSessions.indices) {
                list += "$i: ${trainingSessions[i]}\n"
            }
            list
        }
    }
}

