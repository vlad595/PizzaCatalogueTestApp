package com.example.pizzacataloguetestapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.pizzacataloguetestapplication.ui.theme.PizzaCatalogueTestApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PizzaCatalogueTestApplicationTheme {

            }
        }
    }
}

@Composable
fun MainScreen(){
    Column(){
        Row(){
            Button(
                onClick = { }
            ) {

            }
            Column(

            ) {
                Text(
                    text = "Pizzas"
                )
                Text(
                    text = "Midnight Harvest"
                )
            }

            Button(
                onClick = { }
            ) {

            }

        }
    }
}