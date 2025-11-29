package com.example.nefis

import android.view.ViewGroup
import androidx.leanback.widget.ImageCardView
import androidx.leanback.widget.Presenter
import androidx.core.content.ContextCompat

class Card : Presenter() {
    override fun onCreateViewHolder(parent: ViewGroup): ViewHolder {
        val cardView = ImageCardView(parent.context).apply {
            isFocusable = true
            isFocusableInTouchMode = true
            setMainImageDimensions(313, 176)
            // CORRECCIÓN: Usamos un color estándar como fallback si lb_default_brand_color no existe
            // Si quieres usar el color de Leanback, debes asegurar que tu tema herede de Theme.Leanback
            setInfoAreaBackgroundColor(ContextCompat.getColor(context, android.R.color.darker_gray))
        }
        return ViewHolder(cardView)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, item: Any) {
        val video = item as Video
        val cardView = viewHolder.view as ImageCardView

        cardView.titleText = video.title
        cardView.contentText = video.subtitle
        // CORRECCIÓN: Usa posterResId (corregido en Video.kt)
        cardView.mainImage = ContextCompat.getDrawable(cardView.context, video.posterResId)
    }

    override fun onUnbindViewHolder(viewHolder: ViewHolder) {
        // Limpieza de recursos (opcional)
    }
}