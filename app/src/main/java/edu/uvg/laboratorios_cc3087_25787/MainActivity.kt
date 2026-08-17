package edu.uvg.laboratorios_cc3087_25787

import android.os.Bundle
import android.util.Log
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

    private val TAG = "LAB6_25787"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate") // Registro de onCreate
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

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }
}