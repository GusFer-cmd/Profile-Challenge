package com.example.perfildesafio.Components.Profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.perfildesafio.R
import com.example.perfildesafio.ui.theme.DMsansFamily
import com.example.perfildesafio.ui.theme.Purple40
import com.example.perfildesafio.ui.theme.Purple80
import com.example.perfildesafio.ui.theme.PurpleGrey80

@Composable
fun ProfileLinks(
    url: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 13.dp, vertical = 0.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        Icon(
            painter = painterResource(R.drawable.outline_link_2_24),
            contentDescription = "Link",
            tint = Purple40,
            modifier = Modifier
                .size(12.dp)
        )

        Spacer(Modifier.width(1.dp))

        Text(
            text = buildAnnotatedString {

                pushLink(
                    LinkAnnotation.Url(
                        url = url,
                        styles = TextLinkStyles(
                            style = SpanStyle(
                                color = Purple40,
                                textDecoration = TextDecoration.Underline
                            )
                        )
                    )
                )

                append("Então surge uma aranha")

                pop()
            },
            fontFamily = DMsansFamily,
            fontWeight = FontWeight.W400,
            fontSize = 12.sp,
            color = Purple80
        )
    }
}

@Preview
@Composable
fun ProfileLinksPreview() {
    ProfileLinks(
        url = "https://dontstarve.fandom.com/wiki/Webber"
    )
}