package com.jjx51.workshoptesting.onboarding.ui.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

/*
 * File: OnboardingActionButton.kt
 * Description: [Short description]
 *
 * Created by: Jorge Luis Hernández Núñez
 * Created on: 03/08/26
 * Last modified: 03/08/26
 */
@Composable
fun OnboardingActionButton(
    @StringRes buttonTextRes: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier.fillMaxWidth().height(50.dp)
    ) {
        Text(
            text = stringResource(id = buttonTextRes),
            style = MaterialTheme.typography.labelLarge
        )
    }
}
