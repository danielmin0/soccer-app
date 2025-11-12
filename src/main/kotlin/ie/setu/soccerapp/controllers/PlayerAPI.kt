package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.Player

class PlayerAPI {
    private var players = ArrayList<Player>()

    fun add(player: Player): Boolean {
        return players.add(player)
    }

    fun listAllPlayers(): String {
        return if (players.isEmpty()) {
            "No players stored"
        } else {
            var list = ""
            for (i in players.indices) {
                list += "${i}: ${players[i]}\n"
            }
            list
        }
    }
}
