package com.example.randomjokes.jokes

interface JokeRequest {

    fun getMoreJokes() : List<String>
}