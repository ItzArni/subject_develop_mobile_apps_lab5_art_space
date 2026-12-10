package ru.kemsu.mobile.lab5.artspace.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import ru.kemsu.mobile.lab5.artspace.R

data class Artwork(@DrawableRes val image: Int, @StringRes val title: Int)

const val ARTWORK_COUNT = 3

// Условие лабораторной: переключение отображаемых данных через when.
fun artworkAt(index: Int): Artwork = when (index) {
    0 -> Artwork(R.drawable.art1, R.string.art1)
    1 -> Artwork(R.drawable.art2, R.string.art2)
    else -> Artwork(R.drawable.art3, R.string.art3)
}

