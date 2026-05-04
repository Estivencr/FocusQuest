package com.focusquest.app.data

data class PlayerData(
    val level: Int = 1,
    val hp: Int = 100,
    val maxHp: Int = 100,
    val xp: Int = 0,
    val xpToNextLevel: Int = 100,
    val sessionsToday: Int = 0,
    val minutesToday: Int = 0
) {
    val levelTitle: String get() = when (level) {
        1 -> "Aprendiz"
        2 -> "Estudiante"
        3 -> "Escolar"
        4 -> "Erudito"
        5 -> "Sabio"
        else -> "Gran Maestro"
    }

    val characterEmoji: String get() = when (level) {
        1 -> "🧙"
        2 -> "🧙‍♂️"
        3 -> "⚔️🧙‍♂️"
        4 -> "🦸"
        5 -> "🦸‍♂️"
        else -> "👑"
    }
}