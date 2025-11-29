package com.example.nefis

import android.os.Bundle
import androidx.fragment.app.FragmentActivity
import android.net.Uri
import android.util.Log
import android.widget.MediaController
import android.widget.VideoView
import android.widget.TextView // Importar TextView

class PlayActivity : FragmentActivity() {

    companion object{
        const val MOVIE_EXTRA="extra:movie"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_play)

        // CORRECCIÓN 1: Usar el ID correcto del layout (video_view)
        val videoView = findViewById<VideoView>(R.id.video_view)
        val titleView = findViewById<TextView>(R.id.video_title)
        val descriptionView = findViewById<TextView>(R.id.video_description)

        val video: Video? =intent.getParcelableExtra<Video>(PlayActivity.MOVIE_EXTRA)

        if (video != null) {
            // CORRECCIÓN 2: Usar el nombre de campo correcto (videoResId) de la clase Video.kt
            val path = "android.resource://" + packageName + "/" + video.videoResId
            val uri = Uri.parse(path)

            // Mostrar descripción y título
            titleView.text = video.title
            descriptionView.text = video.description

            // Configurar reproductor
            val mediaController = MediaController(this)
            mediaController.setAnchorView(videoView)
            videoView.setMediaController(mediaController)

            videoView.setVideoURI(uri)
            videoView.requestFocus()
            videoView.start()
        }
    }
}