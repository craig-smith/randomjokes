package com.example.randomjokes.jokes

import java.util.concurrent.atomic.AtomicInteger


class JokeRequestImpl : JokeRequest {

    //thread safe integer to keep page count
    val page = AtomicInteger(0)

    //actual request to the jokes service. gets 10 jokes at a time
    override fun getMoreJokes(): List<String> {
        val currentPage = page.incrementAndGet()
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
        val obj = response.jsonObject.getJSONArray("results")
        val result = Array(obj.length()) { i -> obj.getJSONObject(i).getString("joke") }
        return result.toList()
    }
}