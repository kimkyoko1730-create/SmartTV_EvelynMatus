package com.example.nefis

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.leanback.app.BrowseSupportFragment
import androidx.leanback.widget.ArrayObjectAdapter
import androidx.leanback.widget.HeaderItem
import androidx.leanback.widget.ListRow
import androidx.leanback.widget.ListRowPresenter
import androidx.leanback.widget.OnItemViewClickedListener

class MainFragment: BrowseSupportFragment() {
    private lateinit var rowsAdapter: ArrayObjectAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        title = "Netflix Pirata - 5x5"

        rowsAdapter = ArrayObjectAdapter(ListRowPresenter())
        loadRows()
        adapter = rowsAdapter
        setupEventListeners()
    }


    private fun loadRows() {
        // --- CATEGORÍA 1: ANIME ---
        val videosCat1 = ArrayObjectAdapter(Card())
        videosCat1.addAll(0, listOf(
            Video("Satoru Gojo", "Sub 1.1", R.mipmap.satoru, "Un dia feliz y lleno de felicidad.", R.raw.satu),
            Video("Bakugou Katsuki", "Sub 1.2", R.mipmap.bakugou, "Personalidad egosentrica feliz.", R.raw.baku),
            Video("Kou Tanaka", "Sub 1.3", R.mipmap.anime3, "Momentos inolvidales de Kou.", R.raw.kou),
            Video("Futaba Yoshioka", "Sub 1.4", R.mipmap.anime4, "Momento especial lleno de felicidad.", R.raw.yoshi),
            Video("Demonio Tomoe", "Sub 1.5", R.mipmap.tomoe, "Momentos ramdom.", R.raw.tomo)
        ))
        val header1 = HeaderItem(0, "Anime")
        rowsAdapter.add(ListRow(header1, videosCat1))


        // --- CATEGORÍA 2: Actores ---
        val videosCat2 = ArrayObjectAdapter(Card())
        videosCat2.addAll(0, listOf(
            Video("Jang Joon-Woo", "Sub 3.1", R.mipmap.jang, "Personalidad cruel pero interesante.", R.raw.jang),
            Video("Lee Min-Ho", "Sub 3.2", R.mipmap.lee, "Mejores momentos.", R.raw.lee),
            Video("Song Joong-Ki", "Sub 3.3", R.mipmap.song, "Interesante actor muy guapo.", R.raw.park),
            Video("Park Hyung-Sik", "Sub 3.4", R.mipmap.mimin, "Te dedica una frase bonita y se ve muy tierno.", R.raw.mimin),
            Video("Park Seo-Joon", "Sub 3.5", R.mipmap.park, "Protegiendo a una chica de su ex.", R.raw.seojoon)
        ))
        val header2 = HeaderItem(1, "Actores")
        rowsAdapter.add(ListRow(header2, videosCat2))


        // --- CATEGORÍA 3: ACCIÓN ---
        val videosCat3 = ArrayObjectAdapter(Card())
        videosCat3.addAll(0, listOf(
            Video("Descendants of the Sun", "Sub 4.1", R.mipmap.desendientes, "Una grabacion de una confesión muy linda.", R.raw.sun),
            Video("La Gloria", "Sub 4.2", R.mipmap.gloria1, "Momento mas esperado y caotico.", R.raw.gloria),
            Video("Jerarquía", "Sub 4.3", R.mipmap.jerarquia, "Estudiante de elite emiten una gerarquia muy interesante.", R.raw.jera),
            Video("My Name", "Sub 4.4", R.mipmap.name, "Un asesinato y una venganza muy sangrienta.", R.raw.name),
            Video("The Uncanny Counter", "Sub 4.5", R.mipmap.the, "Casadores de demonios o espiritus.", R.raw.the)
        ))
        val header3 = HeaderItem(2, "Acción")
        rowsAdapter.add(ListRow(header3, videosCat3))


        // --- CATEGORÍA 4: ROMANCE ---
        val videosCat4 = ArrayObjectAdapter(Card())
        videosCat4.addAll(0, listOf(
            Video("Amor en la puerta de al lado", "Sub 4.1", R.mipmap.amor, "Amor desde infancia.", R.raw.amor),
            Video("Propuesta Laboral", "Sub 4.2", R.mipmap.propuesta, "Amor en la oficina con el jefe.", R.raw.pro),
            Video("Un Amor Predestinado", "Sub 4.3", R.mipmap.unamor, "Un amor muy caotico pero lindo.", R.raw.destino),
            Video("Tu Tiempo Llama", "Sub 4.4", R.mipmap.tiempo, "Un amor de juventud.", R.raw.time),
            Video("Urgencias Existenciales", "Sub 4.5", R.mipmap.urgencias, "Del odio al amor y mas.", R.raw.urgencias)
        ))
        val header4 = HeaderItem(3, "Romance")
        rowsAdapter.add(ListRow(header4, videosCat4))


        // --- CATEGORÍA 5: Series ---
        val videosCat5 = ArrayObjectAdapter(Card())
        videosCat5.addAll(0, listOf(
            Video("La Piloto", "Sub 5.1", R.mipmap.piloto, "Una piloto muy astuta.", R.raw.piloto),
            Video("La Reina del Sur", "Sub 5.2", R.mipmap.reina, "Una mujer al mando que se encarga del negocio del narcotrafico en el sur.", R.raw.reina),
            Video("Rosario Tijeras", "Sub 5.3", R.mipmap.rosario, "Trabajando para una persona sin saber que eran narcos.", R.raw.rosario),
            Video("El Monstruo de la Vieja Seul", "Sub 5.4", R.mipmap.monstruo, "Mounstros acechando en la vieja seul.", R.raw.seul),
            Video("Héroes de Guardia", "Sub 5.5", R.mipmap.guardia, "Un exmilitar trata de manera diferente a sus pacientes.", R.raw.guardia)
        ))
        val header5 = HeaderItem(4, "Series")
        rowsAdapter.add(ListRow(header5, videosCat5))
    }

    private fun setupEventListeners() {
        onItemViewClickedListener = OnItemViewClickedListener { _, video, _, _ ->
            val intent = Intent(requireContext(), PlayActivity::class.java).apply {
                putExtra(PlayActivity.MOVIE_EXTRA, video as Video)
            }
            startActivity(intent)
        }
    }
}