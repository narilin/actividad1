package com.example.myapplication3.ui.Components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication3.R

@Composable
fun Botones() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Botón izquierda - Eliminar completadas
        Row(
            modifier = Modifier
                .width(160.dp) // ← un poco más ancho
                .border(1.dp, Color(0xFF7C6FCD), RoundedCornerShape(12.dp))
                .padding(horizontal = 12.dp, vertical = 12.dp), // ← menos padding horizontal
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.basura),
                contentDescription = "Eliminar",
                modifier = Modifier.size(18.dp) // ← ícono un poco más pequeño
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = "Eliminar",
                color = Color(0xFF7C6FCD),
                fontSize = 12.sp // ← bajamos el tamaño
            )
        }

        // Botón derecha - Nueva tarea
        Row(
            modifier = Modifier
                .width(160.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color(0xFF5C4DB1))
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.mas),
                contentDescription = "Agregar",
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "Nueva tarea",
                color = Color.White,
                fontSize = 12.sp
            )
        }
    }
}