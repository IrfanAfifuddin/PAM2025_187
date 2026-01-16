package com.example.hewanpam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.hewanpam.ui.navigation.NavGraph
import com.example.hewanpam.ui.theme.HewanPAMTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HewanPAMTheme {
                NavGraph()
            }
        }

    }
}
