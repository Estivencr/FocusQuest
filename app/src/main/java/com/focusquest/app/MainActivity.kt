package com.focusquest.app
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.focusquest.app.data.PrefsManager
import com.focusquest.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefs: PrefsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        prefs = PrefsManager(this)
        updateUI()

        binding.btnStartSession.setOnClickListener {
            startActivity(Intent(this, TimerActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        updateUI()
    }

    private fun updateUI() {
        val player = prefs.loadPlayer()
        binding.tvCharacterEmoji.text = player.characterEmoji
        binding.tvLevel.text = "Nivel ${player.level} — ${player.levelTitle}"
        binding.tvHPText.text = "${player.hp} / ${player.maxHp}"
        binding.tvXPText.text = "${player.xp} / ${player.xpToNextLevel} XP para nivel ${player.level + 1}"
        binding.pbHP.progress = (player.hp * 100 / player.maxHp)
        binding.pbXP.progress = (player.xp * 100 / player.xpToNextLevel)
        binding.tvSessionsCount.text = player.sessionsToday.toString()
        binding.tvMinutesCount.text = player.minutesToday.toString()
    }
}