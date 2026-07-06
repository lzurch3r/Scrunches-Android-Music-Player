package com.lzurch3r.scrunchesapp.viewmodel

import android.app.Application
import android.media.MediaPlayer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import com.lzurch3r.scrunchesapp.R
import com.lzurch3r.scrunchesapp.data.Song
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.vector.ImageVector

class MusicViewModel(application: Application) : AndroidViewModel(application) {
    private var mediaPlayer: MediaPlayer? = null

    val songs = listOf(
        Song(
            title = "03 Profile Select",
            artist = "MinaOST",
            songRes = R.raw.profile_select,
            imageRes = R.drawable.mina_ost_album
        ),
        Song(
            title = "13 Embarked East (Outskirts)",
            artist = "MinaOST",
            songRes = R.raw.embarked_east_outskirts,
            imageRes = R.drawable.mina_ost_album
        ),
        Song(
            title = "19 Tower Climb",
            artist = "MinaOST",
            songRes = R.raw.tower_climb,
            imageRes = R.drawable.mina_ost_album
        )
    )

    var currentSongIndex = 0
    var isPlaying by mutableStateOf(false)

    fun playSong(index: Int) {
        mediaPlayer?.release()
        currentSongIndex = index
        mediaPlayer = MediaPlayer.create(
            getApplication(),
            songs[index].songRes
        )
        mediaPlayer?.start()
        isPlaying = true

        mediaPlayer?.setOnCompletionListener {
            nextSong()
        }
    }

    fun pauseSong() {
        mediaPlayer?.pause()
        isPlaying = false
    }

    fun resumeSong() {
        mediaPlayer?.start()
        isPlaying = true
    }

    fun nextSong() {
        currentSongIndex = (currentSongIndex + 1) % songs.size

        playSong(currentSongIndex)
    }

    fun togglePlayback() {
        if (isPlaying) {
            pauseSong()
        } else {
            resumeSong()
        }
    }

    fun previousSong() {
        currentSongIndex =
            if (currentSongIndex - 1 < 0)
                songs.size - 1
            else
                currentSongIndex - 1
        playSong(currentSongIndex)
    }

    fun getCurrentPosition(): Int {
        return mediaPlayer?.currentPosition ?: 0
    }

    fun getDuration(): Int {
        return mediaPlayer?.duration ?: 1
    }

    fun seekTo(position: Int) {
        mediaPlayer?.seekTo(position)
    }

    override fun onCleared() {
        super.onCleared()
        mediaPlayer?.release()
    }

    fun formatDuration(duration: Int): String {
        val minutes = duration / 1000 / 60
        val seconds = (duration / 1000) % 60
        return String.format("%d:%02d", minutes, seconds)
    }

    fun controlIcon(): ImageVector {
        return if (isPlaying) {
            Icons.Default.Clear
        }
        else {
            Icons.Default.PlayArrow
        }
    }
}