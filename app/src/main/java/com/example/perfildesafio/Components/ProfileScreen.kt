package com.example.perfildesafio.Components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.perfildesafio.Components.Container.Container
import com.example.perfildesafio.Components.Profile.ProfileAnalytics
import com.example.perfildesafio.Components.Profile.ProfileDescription
import com.example.perfildesafio.Components.Profile.ProfileHeader
import com.example.perfildesafio.Components.Profile.ProfileLinks
import com.example.perfildesafio.R
import com.example.perfildesafio.ui.theme.Black
import com.example.perfildesafio.ui.theme.DMsansFamily
import com.example.perfildesafio.ui.theme.LightGray
import com.example.perfildesafio.ui.theme.Purple40
import com.example.perfildesafio.ui.theme.Purple80
import com.example.perfildesafio.ui.theme.White

@Composable
fun ProfileScreen(
    modifier: Modifier
) {
    var fome by rememberSaveable {
        mutableStateOf(175)
    }
    var vida by rememberSaveable {
        mutableStateOf(175)
    }
    var sanidade by rememberSaveable {
        mutableStateOf(100)
    }

    var isFavorite by rememberSaveable { mutableStateOf(false) }

    fun onClick() {
        isFavorite = !isFavorite

        if (isFavorite) {
            sanidade += 1
        } else {
            sanidade -= 1
        }
    }

    Container {
        Column(
            modifier = Modifier
                .fillMaxWidth()
        ) {

            ProfileHeader(modifier = Modifier)

            Spacer(Modifier.height(38.dp))

            ProfileDescription(
                name = "Webber",
                tag = "O Indigestível",
                description = "Webber é um jovem monstro educado que se preocupa profundamente com todos os seus amigos, humanos ou não."
            )

            Spacer(Modifier.height(12.dp))

            ProfileLinks(
                url = "https://dontstarve.fandom.com/wiki/Webber"
            )

            Spacer(Modifier.height(24.dp))

            ProfileAnalytics(
                modifier = Modifier,
                vida = vida.toLong(),
                fome = fome.toLong(),
                sanidade = sanidade.toLong()
            )

            Spacer(Modifier.height(26.dp))

            Button(
                onClick = { onClick()},
                modifier = Modifier
                    .fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    contentColor = White,
                    containerColor = Color.Blue
                )
            ) {

                Row(
                    modifier = Modifier
                        .padding(0.dp, 17.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {

                    if (isFavorite) {
                        Icon(
                            painter = painterResource(R.drawable.baseline_check_24),
                            contentDescription = "Favorito",
                            tint = Color.Green
                        )
                    } else {
                        Icon(
                            painter = painterResource(R.drawable.baseline_add_circle_outline_24),
                            contentDescription = "Adicionar Favorito",
                            tint = White
                        )
                    }

                    Spacer(Modifier.width(2.dp))

                    if(isFavorite) {
                        Text(
                            text = "Favorito",
                            fontFamily = DMsansFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            lineHeight = 20.sp,
                        )
                    } else {
                        Text(
                            text = "Adicionar Favorito",
                            fontFamily = DMsansFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 20.sp,
                            lineHeight = 20.sp,
                        )
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun ProfileScreenPreview() {
    ProfileScreen(modifier = Modifier)
}
