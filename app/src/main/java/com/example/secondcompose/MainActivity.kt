package com.example.secondcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.secondcompose.screens.QuoteDetail
import com.example.secondcompose.screens.QuoteListScreen
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        CoroutineScope(Dispatchers.IO).launch {
            DataManager.loadAssetsFromFile(this@MainActivity)
        }

        setContent { App() }
    }
}

@Composable
fun App() {
    if(DataManager.isDataLoaded.value){

        val currentPage by remember { derivedStateOf { DataManager.currentPage.value } }

        if (currentPage == Pages.LISTING) {
            QuoteListScreen(
                data = DataManager.data,
                onClick = { DataManager.switchPages(it) }
            )
        } else {
            DataManager.currentQuote?.let {QuoteDetail(it)}
        }
    }
    else {
        Box(
             contentAlignment = Alignment.Center,
             modifier = Modifier.fillMaxSize(1f)
        ) {
            Text(
                text = "Loading....",
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}

enum class Pages{
    LISTING,
    DETAIL
}