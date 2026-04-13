package com.example.navegacion2.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@Composable
fun Screen02(onNavigateToScreen03:(String)->Unit){
    var text by remember { mutableStateOf("") }
    Box(
        modifier = Modifier.fillMaxSize().background(Color.Magenta),
        contentAlignment = Alignment.Center
    ){
        Column(verticalArrangement = Arrangement.SpaceAround,
            horizontalAlignment = Alignment.CenterHorizontally)
        {
            Text("Screen02")
            OutlinedTextField(
                value=text,
                {text=it},
                label={Text("Introducir parámetro")}
            )
            Button(onClick = {onNavigateToScreen03(text)}) {
                    Text("Next")
            }
        }
    }
}