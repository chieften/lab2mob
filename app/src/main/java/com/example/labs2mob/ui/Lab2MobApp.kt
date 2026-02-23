package com.example.labs2mob.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.labs2mob.R
import com.example.labs2mob.data.ArtworkList
import com.example.labs2mob.ui.components.NavigationControls

@Composable
fun Lab2MobApp() {
    val artworks = ArtworkList.artworks
    var currentIndex by rememberSaveable { mutableStateOf(0) }

    val currentArtwork = artworks[currentIndex]
    val isFirst = currentIndex == 0
    val isLast = currentIndex == artworks.lastIndex

    val paddingMain = dimensionResource(R.dimen.padding_main)
    val imageVerticalMargin = dimensionResource(R.dimen.image_vertical_margin)
    val descriptionVerticalMargin = dimensionResource(R.dimen.description_vertical_margin)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingMain)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Image(
            painter = painterResource(id = currentArtwork.imageResId),
            contentDescription = stringResource(R.string.content_description_artwork),
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(vertical = imageVerticalMargin),
            contentScale = ContentScale.Fit
        )

        Column(
            modifier = Modifier.padding(vertical = descriptionVerticalMargin),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(currentArtwork.titleResId),
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center
            )
            Text(
                text = "${stringResource(currentArtwork.authorResId)}, ${stringResource(currentArtwork.yearResId)}",
                style = MaterialTheme.typography.bodyLarge,
                textAlign = TextAlign.Center
            )
        }

        NavigationControls(
            isPrevEnabled = !isFirst,
            isNextEnabled = !isLast,
            onPrev = { currentIndex-- },
            onNext = { currentIndex++ }
        )
    }
}