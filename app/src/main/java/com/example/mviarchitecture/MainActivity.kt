package com.example.mviarchitecture

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mviarchitecture.state.MainIntent
import com.example.mviarchitecture.ui.theme.MVIArchitectureTheme
import com.example.mviarchitecture.viewModel.MVIViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVIArchitectureTheme {
                val viewModel : MVIViewModel = viewModel()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding))

                }
            }
        }
    }
}


@Composable
fun MainScreen(viewModel: MVIViewModel, modifier: Modifier) {
    val state = viewModel.state
    Box(
        modifier = modifier.fillMaxSize()) {
        if (state.isLoading) {
            CircularProgressIndicator(Modifier.align(Alignment.Center))
        }

        Column {
            Button(onClick = { viewModel.processIntent(MainIntent.FetchData) }) {
                Text("Fetch Data")
            }
            Spacer(modifier = Modifier.height((8.dp)))
            Button(onClick = { viewModel.processIntent(MainIntent.ClearData)}) {
                Text("Clear Data")
            }
            Spacer(modifier = Modifier.height((8.dp)))
            Button(onClick = { viewModel.processIntent(MainIntent.RefreshData)}) {
                Text("Refresh Data")
            }
            Spacer(modifier = Modifier.height((8.dp)))
            Button(onClick = { viewModel.processIntent(MainIntent.SimulateError)}) {
                Text("Simulate Error")
            }

            LazyColumn {
                items(state.items) { item ->
                    Text(text = item, modifier = Modifier.padding(8.dp))
                }
            }

            state.error?.let { Text(text = it, color = Color.Red) }
        }


    }
}