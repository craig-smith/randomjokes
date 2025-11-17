package com.example.randomjokes.jokes

import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.DelicateCoroutinesApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.newSingleThreadContext
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import java.util.LinkedList
import java.util.Queue
import java.util.Stack

class RandomJokeImpl : RandomJoke {
    //joke queue, keeps 5 jokes ready to view, get new jokes in background
    //queue is first in first out
    private val jokes: Queue<String> = LinkedList()

    //lock for joke stack
    private val lock : Mutex = Mutex()
    private val jokeRequest: JokeRequest = JokeRequestImpl()

    @OptIn(ExperimentalCoroutinesApi::class)
    override suspend fun getJokeCount(): Int {
        lock.withLock {
            return jokes.size
        }
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    override suspend fun getRandomJoke(): String {
        //if empty, initialize the stack
        if (jokes.isEmpty()) {
            loadMoreJokes()
        }
        //if less than 5 jokes, get new in background
        Log.d("randomJoke", "joke count: ${getJokeCount()}")
        if (getJokeCount() <= 5) {
            CoroutineScope(Dispatchers.IO).launch {
                loadMoreJokes()
            }
        }
        //use lock to return next joke immediately
        lock.withLock {
            return jokes.poll()
        }
    }


    @OptIn(ExperimentalCoroutinesApi::class)
    private suspend fun loadMoreJokes() {
        Log.d("randomJoke", "getting jokes")
        //get next 10 jokes
        val newJokes = jokeRequest.getMoreJokes()
        //using lock, add 10 jokes to the stack
        lock.withLock {
            newJokes.forEach { it -> jokes.offer(it) }
        }

    }

}