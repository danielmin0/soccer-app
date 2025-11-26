package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.Player

//This class stores players and lets us add and list them
class PlayerAPI {

    // list to store all players
    private var players = ArrayList<Player>()

    // Add a new player to the list
    fun add(player: Player): Boolean {
        return players.add(player)
    }

    // List all players in a simple numbered format
    fun listAllPlayers(): String {
        return if (players.isEmpty()) {
            "No players stored"
        } else {
            var list = ""
            for (i in players.indices) {
                list += "$i: ${players[i]}\n"
            }
            list
        }
    }
}
