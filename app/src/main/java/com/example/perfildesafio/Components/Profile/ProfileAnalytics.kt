package com.example.perfildesafio.Components.Profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.perfildesafio.ui.theme.Black
import com.example.perfildesafio.ui.theme.DividerColor

@Composable
fun ProfileAnalytics(
    modifier: Modifier,
    vida: Long,
    fome: Long,
    sanidade: Long
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .padding(19.dp, 0.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        ProfileStatusNumber(
            modifier = Modifier,
            number = vida,
            description = "Vida"
        )

        VerticalDivider(
            color = DividerColor,
            thickness = 1.dp,
            modifier = Modifier
                .height(32.dp)
                .padding(horizontal = 16.dp)
        )

        ProfileStatusNumber(
            modifier = Modifier,
            number = sanidade,
            description = "Sanidade"
        )

        VerticalDivider(
            color = DividerColor,
            thickness = 1.dp,
            modifier = Modifier
                .height(32.dp)
                .padding(horizontal = 16.dp)
        )

        ProfileStatusNumber(
            modifier = Modifier,
            number = fome,
            description = "Fome"
        )
    }
}

@Preview
@Composable
fun ProfileAnalyticsPreview() {
    ProfileAnalytics(
        modifier = Modifier,
        vida = 175,
        fome = 175,
        sanidade = 100
    )
}