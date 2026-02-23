package com.example.labs2mob.data

import com.example.labs2mob.R

object ArtworkList {
    val artworks: List<Artwork> = listOf(
        Artwork(
            imageResId = R.drawable.img1,
            titleResId = R.string.img1_title,
            authorResId = R.string.img1_author,
            yearResId = R.string.img1_year
        ),
        Artwork(
            imageResId = R.drawable.img2,
            titleResId = R.string.img2_title,
            authorResId = R.string.img2_author,
            yearResId = R.string.img2_year
        ),
        Artwork(
            imageResId = R.drawable.img3,
            titleResId = R.string.img3_title,
            authorResId = R.string.img3_author,
            yearResId = R.string.img3_year
        ),
        Artwork(
            imageResId = R.drawable.img4,
            titleResId = R.string.img4_title,
            authorResId = R.string.img4_author,
            yearResId = R.string.img4_year
        )
    )
}