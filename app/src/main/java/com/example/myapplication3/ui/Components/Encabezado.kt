package com.example.myapplication3.ui.Components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication3.R
import com.example.myapplication3.ui.Screens.HomeScreen
import com.example.myapplication3.ui.theme.MyApplication3Theme


@Composable
fun Encabezado() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)

    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "Mis Tareas",
                    fontWeight = FontWeight.Bold,
                    fontSize = 32.sp
                )

                Text(
                    text = "Hoy es un buen día para codificar \uD83D\uDCBB\uD83C\uDF1F",
                    fontSize = 16.sp
                )
            }
            Box(
                modifier = Modifier
                    .size(80.dp),

                contentAlignment = Alignment.Center

            ) {
                Image(
                    painter = painterResource(id = R.drawable.sol),
                    contentDescription = "Sol",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(120.dp)
                )
            }

        }

    }
}


@Preview(showSystemUi = true)
@Composable
fun HomePreview() {
    MyApplication3Theme() {
        HomeScreen()
    }
}