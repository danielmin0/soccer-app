package ie.setu.soccerapp.main

import ie.setu.soccerapp.controllers.PlayerAPI
import ie.setu.soccerapp.models.Player
import ie.setu.soccerapp.controllers.TrainingAPI
import ie.setu.soccerapp.models.Training
import ie.setu.soccerapp.controllers.TrainingPlayersAPI
import ie.setu.soccerapp.models.TrainingPlayers
import java.util.*
import ie.setu.soccerapp.utils.isValidPosition
import ie.setu.soccerapp.utils.isValidParticipation

// create the API objects
private val playerAPI = PlayerAPI()
private val trainingAPI = TrainingAPI()
private val trainingPlayersAPI = TrainingPlayersAPI()

// scanner for reading user input
private val scanner = Scanner(System.`in`)

fun main() {
    println("Welcome to the Soccer App!")
    var option: Int
    do {
        option = mainMenu()
        // handle the menu choices
        when (option) {
            1 -> addPlayer()
            2 -> listPlayers()
            3 -> addTraining()
            4 -> listTrainings()
            5 -> addTrainingPlayer()
            6 -> listTrainingPlayers()
            7 -> generateReports()
            0 -> println("Exiting App...")
            else -> println("Invalid option. Try again.")
        }
    } while (option != 0)
}

// show the menu and return the option picked
fun mainMenu(): Int {
    println(
        """
        |--------------------------------
        |      SOCCER APP - MAIN MENU
        |--------------------------------
        |  1. Add Player
        |  2. List All Players
        |--------------------------------
        |  3. Add Training Session
        |  4. List All Training Sessions
        |--------------------------------
        |  5. Add Training Player Record
        |  6. List All Training Player Records
        |  7. Generate Training Reports
        |--------------------------------
        |  0. Exit
        |--------------------------------
    """.trimMargin()
    )
    print("Enter option: ")
    return scanner.nextInt()
}

fun addPlayer() {
    print("Enter Player ID: ")
    val id = scanner.nextInt()
    scanner.nextLine()
    print("Enter Player Name: ")
    val name = scanner.nextLine()
    print("Enter Player Position (GK/DEF/MID/FWD): ")
    val position = scanner.nextLine()
    if (!isValidPosition(position)) {
        println("Invalid position. Use GK, DEF, MID or FWD.")
        return
    }
    print("Enter Salary: ")
    val salary = scanner.nextDouble()

    val isAdded = playerAPI.add(Player(id, name, position, salary))
    if (isAdded) println("Player added successfully!")
    else println("Player add failed.")
}

fun listPlayers() {
    println(playerAPI.listAllPlayers())
}

fun addTraining() {
    print("Enter Session ID: ")
    val id = scanner.nextInt()
    scanner.nextLine()
    print("Enter Duration (hours): ")
    val duration = scanner.nextDouble()
    scanner.nextLine()
    print("Enter Date: ")
    val date = scanner.nextLine()
    print("Enter Coach: ")
    val coach = scanner.nextLine()
    print("Enter Area Focus: ")
    val areaFocus = scanner.nextLine()
    print("Enter Location: ")
    val location = scanner.nextLine()

    val isAdded = trainingAPI.add(Training(id, duration, date, coach, areaFocus, location))
    if (isAdded) println("Training session added successfully!")
    else println("Training add failed.")
}

fun listTrainings() {
    println(trainingAPI.listAllTrainings())
}

// link a player to a training session
fun addTrainingPlayer() {
    print("Enter Record ID: ")
    val id = scanner.nextInt()
    scanner.nextLine()
    print("Enter Player ID: ")
    val playerId = scanner.nextInt()
    print("Enter Session ID: ")
    val sessionId = scanner.nextInt()
    print("Enter Time Attended (hours): ")
    val timeAttended = scanner.nextDouble()
    scanner.nextLine()
    print("Is Player Injured? (true/false): ")
    val isInjured = scanner.nextBoolean()
    scanner.nextLine()
    print("Enter Participation Level (low/mid/high): ")
    val participationLevel = scanner.nextLine()
    if (!isValidParticipation(participationLevel)) {
        println("Invalid participation level.")
        return
    }

    val isAdded = trainingPlayersAPI.add(
        TrainingPlayers(id, playerId, sessionId, timeAttended, isInjured, participationLevel)
    )
    if (isAdded) println("Training-player record added successfully!")
    else println("Training-player add failed.")
}

fun listTrainingPlayers() {
    println(trainingPlayersAPI.listAllTrainingPlayers())
}

// show the report for each training session
fun generateReports() {
    println(trainingPlayersAPI.generateTrainingReports())
}
