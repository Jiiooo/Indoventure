package com.indoventure.indoventure.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.indoventure.indoventure.R

@Composable
fun FirstScreen(
    modifier: Modifier = Modifier
    ){
    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxWidth()
    ){
        Image(
            painter = painterResource(id = R.drawable.firstview),
            contentDescription = "First view",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(500.dp, 330.dp)
                .clip(RoundedCornerShape(0.dp, 0.dp, 150.dp, 150.dp))
        )
        Text(
            text = "Platform digital yang menyediakan informasi lengkap dan terperinci tentang destinasi wisata terpencil. Platform ini akan menjadi sumber informasi utama bagi wisatawan yang ingin menjelajahi tempat-tempat alami yang belum banyak diketahui orang.",
            style = MaterialTheme.typography.titleSmall,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .width(300.dp)
                .padding(0.dp, 50.dp),
            maxLines = 7
            )
        Button(onClick = { /*TODO*/ }) {
            Text(text = "Masuk Sabagai Tamu")
        }
        OutlinedButton(onClick = { /*TODO*/ }) {
            Text(text = "Daftar")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun FirstScreenPrev() {
    FirstScreen()
}