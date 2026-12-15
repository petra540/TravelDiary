package com.example.traveldiary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.traveldiary.ui.theme.TravelDiaryTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TravelDiaryApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TravelDiaryApp() {
    val systemDark = isSystemInDarkTheme()
    var darkTheme by rememberSaveable {
        mutableStateOf(systemDark)
    }
    TravelDiaryTheme(darkTheme = darkTheme) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = "Petra's Travel Diary",
                            color = MaterialTheme.colorScheme.primary
                        )
                    },
                    actions = {
                        TextButton(
                            onClick = {
                                darkTheme = !darkTheme
                            }
                        ) {
                            Text(
                                if (darkTheme) "☀" else "☾"
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier.padding(innerPadding)
            ) {
                HomeScreen(
                    onTripClick = {}
                )
            }
        }
    }
}
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TravelDiaryPreview() {
    TravelDiaryApp()
}

