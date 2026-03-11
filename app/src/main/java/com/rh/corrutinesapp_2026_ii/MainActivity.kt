package com.rh.corrutinesapp_2026_ii

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.rh.corrutinesapp_2026_ii.ui.CoroutineApp
import com.rh.corrutinesapp_2026_ii.ui.theme.CorrutinesApp2026IITheme
import com.rh.corrutinesapp_2026_ii.viewmodel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CorrutinesApp2026IITheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CoroutineApp(modifier = Modifier.padding(innerPadding),
                        mainVM = MainViewModel()
                    )
                }
            }
        }
    }
}
