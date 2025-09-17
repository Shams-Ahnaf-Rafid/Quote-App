package com.example.secondcompose

import android.content.Context
import android.util.Log
import androidx.compose.runtime.mutableStateOf
import com.example.secondcompose.models.Quote
import com.google.gson.Gson

object DataManager {

    var data: List<Quote> = emptyList()
    val currentQuote = mutableStateOf<Quote?>(null)
    val currentPage = mutableStateOf(Pages.LISTING)
    val isDataLoaded = mutableStateOf(false)

    fun loadAssetsFromFile(context: Context) {
            val inputStream = context.assets.open("quotes.json")
            val json = inputStream.bufferedReader().use { it.readText() }
            val gson = Gson()
            data = gson.fromJson(json, Array<Quote>::class.java).toList()
            isDataLoaded.value = true

    }

    fun switchPages(quote: Quote?) {
        if (currentPage.value == Pages.LISTING) {
            currentQuote.value = quote
            currentPage.value = Pages.DETAIL
        } else {
            currentQuote.value = null
            currentPage.value = Pages.LISTING
        }
    }
}