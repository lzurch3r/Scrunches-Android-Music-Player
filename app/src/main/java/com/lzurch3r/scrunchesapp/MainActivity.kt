package com.lzurch3r.scrunchesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.lzurch3r.scrunchesapp.ui.theme.ScrunchesAppTheme
import com.lzurch3r.scrunchesapp.viewmodel.MusicViewModel


class MainActivity : ComponentActivity() {  
    private val viewModel: MusicViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        viewModel.playSong(0)
        setContent {
            ScrunchesAppTheme {
                HomeScreen(viewModel)
            }
        }
    }
}