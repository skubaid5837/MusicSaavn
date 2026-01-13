package com.example.musicsaavn.core

import kotlin.time.Duration.Companion.seconds

object HelperFunction {

    fun formatDurationToMinutes(totalSeconds: Int): String {
        return totalSeconds.seconds.toComponents { minutes, seconds, _ ->
            String.format("%02d:%02d", minutes, seconds)
        }
    }
}