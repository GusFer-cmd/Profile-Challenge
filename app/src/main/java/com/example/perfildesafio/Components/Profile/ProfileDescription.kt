package com.example.perfildesafio.Components.Profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.perfildesafio.Components.Container.Container
import com.example.perfildesafio.ui.theme.DMsansFamily
import com.example.perfildesafio.ui.theme.LightGray
import com.example.perfildesafio.R
import com.example.perfildesafio.ui.theme.Black

@Composable
fun ProfileDescription(
    name: String,
    tag: String,
    description: String,
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 13.dp, vertical = 0.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {

            Text(
                text = name,
                fontFamily = DMsansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp,
                color = Black
            )

            Spacer(modifier = Modifier.width(6.dp))

            Image(
                painter = painterResource(R.drawable.verified),
                contentDescription = "Verificado",
                modifier = Modifier
                    .size(22.dp)
            )
        }

        Spacer(modifier = Modifier.height(9.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Start
        ) {

            Icon(
                painter = painterResource(R.drawable.outline_alternate_email_24),
                contentDescription = "Arroba",
                tint = LightGray,
                modifier = Modifier
                    .size(12.dp)
            )

            Text(
                text = tag,
                fontFamily = DMsansFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = LightGray
            )
        }

        Spacer(modifier = Modifier.height(9.dp))

        Text(
            text = description,
            fontFamily = DMsansFamily,
            fontWeight = FontWeight.W400,
            fontSize = 14.sp,
            lineHeight = 20.sp,
            color = LightGray
        )
    }
}

@Preview
@Composable
fun ProfileDescriptionPreview() {
    ProfileDescription(
        name = "Webber",
        tag = "O Indigestível",
        description = "Webber é um jovem monstro educado que se preocupa profundamente com todos os seus amigos, humanos ou não."
    )
}