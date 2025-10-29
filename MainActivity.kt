package com.example.artspace

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat.startActivity
import com.example.artspace.ui.theme.ArtSpaceTheme

//private val Arrangement.CenterHorizontally: Arrangement.Horizontal

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {

    var currentScreen by remember { mutableStateOf(1) }

    when (currentScreen) {
        1 -> Pantalla1(onSiguiente = { currentScreen = 2 })
        2 -> Pantalla2(onAnterior = { currentScreen = 1 })
    }
}


@Composable
fun Pantalla1(onSiguiente: () -> Unit) {
    val modifier: Modifier = Modifier
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(30.dp))

        Image(
            painter = painterResource(R.drawable.noche_estrellada),
            contentDescription = "1",
            modifier = Modifier.size(400.dp)
        )
        Column {
            Text(text = stringResource(id = R.string.titulo)
                ,fontSize=40.sp)
            Text(text = stringResource(id = R.string.autorfecha)
                ,fontSize=30.sp)
        }
        Spacer(modifier = Modifier.height(220.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            val context = LocalContext.current
            Button(onClick = {}) {
                Text(stringResource(R.string.previo))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(onClick = onSiguiente) {
                Text(stringResource(R.string.siguiente))
            }
        }
    }
}

@Composable
fun Pantalla2(onAnterior: () -> Unit) {
    val modifier: Modifier = Modifier
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(30.dp))

        Image(
            painter = painterResource(R.drawable.mona_lisa),
            contentDescription = "1",
            modifier = Modifier.size(400.dp)
        )
        Column {
            Text(text = stringResource(id = R.string.titulo2)
                ,fontSize=40.sp)
            Text(text = stringResource(id = R.string.autorfecha2)
                ,fontSize=30.sp)
        }
        Spacer(modifier = Modifier.height(220.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            val context = LocalContext.current
            Button(onClick = onAnterior) {
                Text(stringResource(R.string.previo))
            }
            Spacer(modifier = Modifier.width(10.dp))
            Button(onClick = {}) {
                Text(stringResource(R.string.siguiente))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ArtSpaceTheme {
        Greeting("Android")
    }
}