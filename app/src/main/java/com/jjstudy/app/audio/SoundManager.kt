package com.jjstudy.app.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.SoundPool
import com.jjstudy.app.R

class SoundManager(context: Context) {

    @Volatile
    var enabled: Boolean = true

    private val soundPool: SoundPool = SoundPool.Builder()
        .setMaxStreams(6)
        .setAudioAttributes(
            AudioAttributes.Builder()
                .setUsage(AudioAttributes.USAGE_GAME)
                .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                .build()
        )
        .build()

    private val sfxButton = soundPool.load(context, R.raw.sfx_button, 1)
    private val sfxCorrect = soundPool.load(context, R.raw.sfx_correct, 1)
    private val sfxCombo = soundPool.load(context, R.raw.sfx_combo, 1)
    private val sfxWrong = soundPool.load(context, R.raw.sfx_wrong, 1)
    private val sfxComplete = soundPool.load(context, R.raw.sfx_complete, 1)
    private val sfxCoin = soundPool.load(context, R.raw.sfx_coin, 1)

    fun playButton() = play(sfxButton, 0.65f)
    fun playCorrect() = play(sfxCorrect, 0.85f)
    fun playCombo() = play(sfxCombo, 0.95f)
    fun playWrong() = play(sfxWrong, 0.85f)
    fun playComplete() = play(sfxComplete, 0.95f)
    fun playCoin() = play(sfxCoin, 0.90f)

    private fun play(soundId: Int, volume: Float) {
        if (!enabled || soundId == 0) return
        soundPool.play(soundId, volume, volume, 1, 0, 1.0f)
    }

    fun release() {
        soundPool.release()
    }
}
