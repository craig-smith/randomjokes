package com.example.randomjokes.jokes

interface RandomJoke {

    suspend fun getRandomJoke() : String
    suspend fun getJokeCount(): Int
}