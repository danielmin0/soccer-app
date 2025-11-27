package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.Training
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class TrainingAPITest {

    private val trainingAPI = TrainingAPI()

    @Test
    fun addTrainingAddsToList() {
        val result = trainingAPI.add(
            Training(
                1,
                2.0,
                "2025-01-01",
                "Coach A",
                "Passing",
                "Pitch 1"
            )
        )

        assertTrue(result)
        val output = trainingAPI.listAllTrainings()
        assertTrue(output.contains("Coach A"))
    }

    @Test
    fun listAllTrainingsReturnsMessageWhenEmpty() {
        val emptyApi = TrainingAPI()
        val output = emptyApi.listAllTrainings()
        assertEquals("No training sessions stored", output)
    }
}
