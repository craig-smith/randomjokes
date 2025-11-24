package com.example.randomjokes.jokes

import android.util.Log
import java.util.concurrent.atomic.AtomicInteger
import kotlin.random.Random


class JokeRequestImpl : JokeRequest {

    //thread safe integer for number of pages
    val pages = AtomicInteger(50)

    //actual request to the jokes service. gets 10 jokes at a time
    override fun getMoreJokes(): List<String> {
        Log.d("randomJoke", "getting jokes internal")
        val currentPage = Random.nextInt(1, pages.get())
        val response = khttp.get(
            url = "https://icanhazdadjoke.com/search",
            headers = mapOf("Accept" to "application/json"),
            params = mapOf(
                "page" to currentPage.toString(),
                "limit" to "10",
                "user-agent" to "myapp",
                "Accept" to "application/json",
                "search" to "list all jokes"
            )
        )

        val totalPages = response.jsonObject.getInt("total_pages")
        pages.set(totalPages)

        val obj = response.jsonObject.getJSONArray("results")
        Log.d("randomJoke", "jokes value: $obj")
        val result = Array(obj.length()) { i -> obj.getJSONObject(i).getString("joke") }
        return result.toList()
    }
}