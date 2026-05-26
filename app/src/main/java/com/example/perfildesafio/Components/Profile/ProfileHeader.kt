package com.example.perfildesafio.Components.Profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.perfildesafio.R
import com.example.perfildesafio.ui.theme.White

@Composable
fun ProfileHeader(
    modifier: Modifier
) {
    Column(
        modifier = Modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(212.dp)
            ) {

                Image(
                    painter = painterResource(R.drawable.background),
                    contentDescription = "Image de Fundo do Perfil",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(shape = RoundedCornerShape(20.dp))
                )
            }

            Image(
                painter = painterResource(R.drawable.webberpic),
                contentDescription = "Imagem de Perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(130.dp)
                    .align(Alignment.BottomCenter)
                    .clip(CircleShape)
                    .border(
                        width = 5.dp,
                        color = White,
                        shape = CircleShape
                    )
            )
        }
    }
}

@Preview
@Composable
fun ProfileHeaderPreview() {
    ProfileHeader(
        modifier = Modifier
    )
}
