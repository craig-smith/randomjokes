package com.example.randomjokes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.randomjokes.jokes.RandomJoke
import com.example.randomjokes.jokes.RandomJokeImpl
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class JokesViewModel(private val coroutineScope: CoroutineScope =
                         CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)) : ViewModel() {
    private val _uiState = MutableStateFlow(JokeUIState("default", 0))
    val uiState = _uiState.asStateFlow()

    private val jokes : RandomJoke = RandomJokeImpl()

    //init the data
    init {
        CoroutineScope(Dispatchers.IO).launch {
            val joke = jokes.getRandomJoke()
            val jokeCount = jokes.getJokeCount()
            _uiState.value = JokeUIState(joke = joke, jokesRemaining = jokeCount)
        }

    }

    //get the next jokes and update the state. Called from the button in UI
    fun getNextJoke() {
       CoroutineScope(Dispatchers.IO).launch {
           val joke = jokes.getRandomJoke()
           val jokeCount = jokes.getJokeCount()
           _uiState.update { JokeUIState(joke = joke, jokesRemaining = jokeCount) }
       }
    }

}