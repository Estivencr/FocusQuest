package com.focusquest.app
import android.os.Bundle
import android.os.CountDownTimer
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.focusquest.app.data.PrefsManager
import com.focusquest.app.databinding.ActivityTimerBinding

class TimerActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTimerBinding
    private lateinit var prefs: PrefsManager
    private var timer: CountDownTimer? = null
    private val SESSION_MS = 25 * 60 * 1000L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTimerBinding.inflate(layoutInflater)
        setContentView(binding.root)
        prefs = PrefsManager(this)
        startTimer()

        binding.btnAbandon.setOnClickListener {
            showAbandonDialog()
        }
    }

    private fun startTimer() {
        val motivations = listOf(
            "¡Mantente enfocado, héroe!",
            "¡Cada minuto suma XP!",
            "¡Eres más fuerte que la distracción!",
            "¡El conocimiento es tu espada!",
            "¡Casi terminas, no te rindas!"
        )

        timer = object : CountDownTimer(SESSION_MS, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val minutes = millisUntilFinished / 1000 / 60
                val seconds = (millisUntilFinished / 1000) % 60
                binding.tvTimer.text = String.format("%02d:%02d", minutes, seconds)
                val index = ((SESSION_MS - millisUntilFinished) / (5 * 60 * 1000))
                    .toInt().coerceIn(0, motivations.size - 1)
                binding.tvMotivation.text = motivations[index]
            }

            override fun onFinish() {
                binding.tvTimer.text = "00:00"
                onSessionComplete()
            }
        }.start()
    }

    private fun onSessionComplete() {
        val player = prefs.addXP(30)
        AlertDialog.Builder(this)
            .setTitle("🎉 ¡Quest Completada!")
            .setMessage(
                "¡Excelente trabajo!\n\n" +
                        "+30 XP ganados\n" +
                        "+10 HP recuperados\n\n" +
                        "Nivel: ${player.level} — ${player.levelTitle}\n" +
                        "HP: ${player.hp}/${player.maxHp}"
            )
            .setPositiveButton("🏆 Volver al inicio") { _, _ -> finish() }
            .setCancelable(false)
            .show()
    }

    private fun showAbandonDialog() {
        AlertDialog.Builder(this)
            .setTitle("⚠️ ¡Peligro!")
            .setMessage("Si abandonas ahora perderás 20 HP.\n¿Continuar de todas formas?")
            .setNegativeButton("⚔️ Quedarme") { dialog, _ -> dialog.dismiss() }
            .setPositiveButton("🏳️ Salir (−20 HP)") { _, _ ->
                timer?.cancel()
                prefs.loseHP(20)
                finish()
            }
            .show()
    }

    @Deprecated("Deprecated in Java")
    override fun onBackPressed() {
        showAbandonDialog()
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}