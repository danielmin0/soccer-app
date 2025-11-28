package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.Training
import ie.setu.soccerapp.persistence.Serializer

class TrainingAPI(private val serializer: Serializer? = null) {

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
                list += "$i: ${trainingSessions[i]}\n"
            }
            list
        }
    }

    @Throws(Exception::class)
    fun load() {
        if (serializer == null) {
            return
        }

        @Suppress("UNCHECKED_CAST")
        val loaded = serializer.read() as? ArrayList<Training>
        if (loaded != null) {
            trainingSessions = loaded
        }
    }

    @Throws(Exception::class)
    fun store() {
        serializer?.write(trainingSessions)
    }
}

