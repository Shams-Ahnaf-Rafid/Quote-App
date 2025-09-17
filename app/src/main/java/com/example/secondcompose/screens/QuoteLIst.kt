package com.example.secondcompose.screens

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import com.example.secondcompose.models.Quote

@Composable
fun QuoteList(data: List<Quote>, onClick: (quote: Quote)-> Unit) {

    LazyColumn {
        items(data, key = { "${it.text}-${it.author}" }) { quote ->
            QuoteListItem(quote, onClick)
        }
    }

}
