package com.dupottisorvetes.app.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.dupottisorvetes.app.ui.theme.DupottiSorvetesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DupottiSorvetesTheme {
                AppNavigation()
            }
        }
    }
}
