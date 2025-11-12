package ie.setu.soccerapp.main

import ie.setu.soccerapp.controllers.PlayerAPI
import ie.setu.soccerapp.models.Player
import java.util.*

private val playerAPI = PlayerAPI()
private val scanner = Scanner(System.`in`)

fun main() {
    println("Welcome to the Soccer App!")
    var option: Int
    do {
        option = mainMenu()
        when (option) {
            1 -> addPlayer()
            2 -> listPlayers()
            0 -> println("Exiting App...")
            else -> println("Invalid option. Try again.")
        }
    } while (option != 0)
}

fun mainMenu(): Int {
    println(

        """
        |--------------------------------
        |      SOCCER APP - MAIN MENU
        |--------------------------------
        |  1. Add Player
        |  2. List All Players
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
    print("Enter Player Position: ")
    val position = scanner.nextLine()
    print("Enter Salary: ")
    val salary = scanner.nextDouble()

    val isAdded = playerAPI.add(Player(id, name, position, salary))
    if (isAdded) println("Player added successfully!")
    else println("Player add failed.")
}

fun listPlayers() {
    println(playerAPI.listAllPlayers())
}
