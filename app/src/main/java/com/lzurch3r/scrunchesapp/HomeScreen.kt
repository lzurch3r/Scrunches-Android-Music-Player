package com.lzurch3r.scrunchesapp

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lzurch3r.scrunchesapp.viewmodel.MusicViewModel
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(viewModel: MusicViewModel){

    val song = viewModel.songs[viewModel.currentSongIndex]

    var sliderPosition by remember { mutableStateOf(0f) }

    LaunchedEffect(Unit) {
        while(true) {
            sliderPosition = viewModel.getCurrentPosition().toFloat()
            delay(500)
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "")
    val rotationAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 12000,
                easing = LinearEasing
            )
        ),
        label = ""
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF141E30),
                        Color(0xFF243B55)
                    )
                )
            )
    ){
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "NOW PLAYING",
                color = Color.LightGray,
                fontSize = 14.sp,
                letterSpacing = 2.sp
            )
            Spacer(modifier = Modifier.height(30.dp))

            //circle artist/album image area
            Card(
                modifier = Modifier
                    .size(320.dp),
                shape = CircleShape,
                colors = CardDefaults.cardColors(
                    containerColor = Color.White.copy(alpha = 0.12f)
                )
            ) {
                Image(
                    painter = painterResource(song.imageRes),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                        .rotate(rotationAngle)
                )
            }
            Spacer(modifier = Modifier.height(40.dp))

            //music label and artist area
            GlassMusicInfo(song)

            Spacer(modifier = Modifier.height(30.dp))

            //seekbar area
            Slider(
                value = sliderPosition,
                onValueChange = {
                    sliderPosition = it
                    viewModel.seekTo(it.toInt())
                },
                valueRange = 0f..viewModel.getDuration().toFloat()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = viewModel.formatDuration(sliderPosition.toInt()),
                    color = Color.LightGray
                )
                Text(
                    text = viewModel.formatDuration(viewModel.getDuration()),
                    color = Color.LightGray
                )


            }
            Spacer(modifier = Modifier.height(40.dp))
            //play/pause button area
            PlaybackControls(viewModel)
        }
    }
}