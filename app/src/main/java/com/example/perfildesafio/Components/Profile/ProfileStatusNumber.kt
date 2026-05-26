package com.example.perfildesafio.Components.Profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.perfildesafio.ui.theme.Black
import com.example.perfildesafio.ui.theme.DMsansFamily
import com.example.perfildesafio.ui.theme.LightGray

@Composable
fun ProfileStatusNumber(
    modifier: Modifier,
    number: Long,
    description: String
) {
    Column(
        modifier = Modifier
            .width(74.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = number.toString(),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = DMsansFamily,
            color = Black
        )

        Spacer(Modifier.height(8.dp))

        Text(
            text = description,
            fontSize = 14.sp,
            fontWeight = FontWeight.W400,
            fontFamily = DMsansFamily,
            color = LightGray
        )
    }
}

@Preview
@Composable
fun ProfileStatusNumberPreview() {
    ProfileStatusNumber(
        modifier = Modifier,
        number = 175,
        description = "Vida"
    )
}