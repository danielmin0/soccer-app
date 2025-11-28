package ie.setu.soccerapp.controllers

import ie.setu.soccerapp.models.Player
import ie.setu.soccerapp.persistence.Serializer

class PlayerAPI(private val serializer: Serializer? = null) {

    // list to store all players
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
                list += "$i: ${players[i]}\n"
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
        val loaded = serializer.read() as? ArrayList<Player>
        if (loaded != null) {
            players = loaded
        }
    }

    @Throws(Exception::class)
    fun store() {
        serializer?.write(players)
    }
}

