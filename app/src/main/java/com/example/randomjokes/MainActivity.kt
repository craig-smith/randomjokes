package com.example.randomjokes

import android.R.attr.onClick
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.randomjokes.ui.theme.RandomJokesTheme


class MainActivity : ComponentActivity() {
    val simpleViewModel: JokesViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            //create the state object
            val simpleViewModel1 = viewModel<JokesViewModel>()

            RandomJokesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        viewModel = simpleViewModel1,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

//compose the view. Text field for the current joke, text field for the jokes remaining, button to load next joke
@Composable
fun Greeting(viewModel: JokesViewModel, modifier: Modifier = Modifier) {
    //observe changes to state object and update UI elements
    val jokesState = viewModel.uiState.collectAsState()
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SelectionContainer() {
            Text(
            //display current joke
            text = jokesState.value.joke,
            modifier = modifier
        )}
        Text(
            //display how many jokes left in the queue
            text = "Jokes remaining: ${jokesState.value.jokesRemaining}"
        )
        Button(onClick = {
            //get the next joke
            viewModel.getNextJoke()
        }) {
            Text(text = "get next joke")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RandomJokesTheme {
        Greeting(JokesViewModel())
    }
}