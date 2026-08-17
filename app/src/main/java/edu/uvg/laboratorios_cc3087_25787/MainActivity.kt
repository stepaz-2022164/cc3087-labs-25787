package edu.uvg.laboratorios_cc3087_25787

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.laboratorios_cc3087.ui.screens.DeportesScreen
import edu.uvg.laboratorios_cc3087_25787.ui.theme.Laboratorios_CC3087_25787Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Laboratorios_CC3087_25787Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    DeportesScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}