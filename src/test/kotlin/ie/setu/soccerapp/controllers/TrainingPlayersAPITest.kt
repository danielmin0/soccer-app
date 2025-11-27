package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.TrainingPlayers
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.Test

class TrainingPlayersAPITest {

    private val trainingPlayersAPI = TrainingPlayersAPI()

    @Test
    fun addTrainingPlayerAddsToList() {
        val result = trainingPlayersAPI.add(
            TrainingPlayers(
                id = 1,
                playerId = 10,
                sessionId = 20,
                timeAttended = 1.5,
                isInjured = false,
                participationLevel = "mid"
            )
        )

        assertTrue(result)
        val output = trainingPlayersAPI.listAllTrainingPlayers()
        assertTrue(output.contains("playerId=10"))
    }

    @Test
    fun generateReportsReturnsMessageWhenEmpty() {
        val output = trainingPlayersAPI.generateTrainingReports()
        assertEquals("No training attendance data available.\n", output)
    }
}
