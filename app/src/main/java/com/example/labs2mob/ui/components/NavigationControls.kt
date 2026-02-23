package com.example.labs2mob.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import com.example.labs2mob.R

@Composable
fun NavigationControls(
    isPrevEnabled: Boolean,
    isNextEnabled: Boolean,
    onPrev: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier
) {
    val buttonHorizontalMargin = dimensionResource(R.dimen.button_horizontal_margin)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = dimensionResource(R.dimen.buttons_vertical_margin)),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Button(
            onClick = onPrev,
            enabled = isPrevEnabled,
            modifier = Modifier
                .weight(1f)
                .padding(end = buttonHorizontalMargin)
        ) {
            Text(stringResource(R.string.btn_previous))
        }
        Button(
            onClick = onNext,
            enabled = isNextEnabled,
            modifier = Modifier
                .weight(1f)
                .padding(start = buttonHorizontalMargin)
        ) {
            Text(stringResource(R.string.btn_next))
        }
    }
}