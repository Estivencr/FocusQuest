package com.focusquest.app.data

import android.content.Context
import android.content.SharedPreferences

class PrefsManager(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences("focusquest_prefs", Context.MODE_PRIVATE)

    fun savePlayer(player: PlayerData) {
        prefs.edit().apply {
            putInt("level", player.level)
            putInt("hp", player.hp)
            putInt("maxHp", player.maxHp)
            putInt("xp", player.xp)
            putInt("xpToNextLevel", player.xpToNextLevel)
            putInt("sessionsToday", player.sessionsToday)
            putInt("minutesToday", player.minutesToday)
            apply()
        }
    }

    fun loadPlayer(): PlayerData {
        return PlayerData(
            level = prefs.getInt("level", 1),
            hp = prefs.getInt("hp", 100),
            maxHp = prefs.getInt("maxHp", 100),
            xp = prefs.getInt("xp", 0),
            xpToNextLevel = prefs.getInt("xpToNextLevel", 100),
            sessionsToday = prefs.getInt("sessionsToday", 0),
            minutesToday = prefs.getInt("minutesToday", 0)
        )
    }

    // Gana XP y sube de nivel si corresponde
    fun addXP(amount: Int): PlayerData {
        var player = loadPlayer()
        var newXP = player.xp + amount
        var newLevel = player.level
        var newXPToNext = player.xpToNextLevel

        if (newXP >= newXPToNext) {
            newXP -= newXPToNext
            newLevel++
            newXPToNext = newLevel * 100  // cada nivel necesita más XP
        }

        player = player.copy(
            xp = newXP,
            level = newLevel,
            xpToNextLevel = newXPToNext,
            sessionsToday = player.sessionsToday + 1,
            minutesToday = player.minutesToday + 25,
            // recupera 10 HP al completar sesión, máximo maxHp
            hp = minOf(player.maxHp, player.hp + 10)
        )
        savePlayer(player)
        return player
    }

    // Pierde HP al abandonar
    fun loseHP(amount: Int): PlayerData {
        var player = loadPlayer()
        player = player.copy(hp = maxOf(0, player.hp - amount))
        savePlayer(player)
        return player
    }
}