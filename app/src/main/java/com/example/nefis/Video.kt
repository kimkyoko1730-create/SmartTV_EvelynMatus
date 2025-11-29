package com.example.nefis

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import androidx.annotation.DrawableRes
import androidx.annotation.RawRes

@Parcelize
data class Video(
    val title:String,
    val subtitle:String,
    @DrawableRes val posterResId: Int, // Cambiado 'image' a 'posterResId' para claridad
    val description:String,
    @RawRes val videoResId: Int
) :Parcelable
