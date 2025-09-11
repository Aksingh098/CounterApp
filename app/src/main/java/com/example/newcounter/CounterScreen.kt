package com.example.newcounter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun CounterScreen(
    modifier: Modifier = Modifier
){
    var counter by remember { mutableStateOf(0) }


    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center




    ) {
        Text(
            text = "CounterApp",



        )
        Text(
            text = counter.toString(),
            fontSize = 200.sp,
            color = if(counter>=10 && counter<=20) Color.Yellow else if (counter>20)Color.Red else Color.Black
        )

        Row {
            Button(
                onClick = {counter++},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Green,
                    contentColor = Color.White
                )

            ) {
                Text(text = "Increment")
            }
            Spacer(modifier = Modifier.width(50.dp))
            Button(
                onClick = {counter--},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Blue,
                    contentColor = Color.White
                )

            ) {
                Text(text = "Decrement")
            }
        }

        Spacer(modifier = Modifier.height(50.dp))

        Button(
            onClick = {counter = 0},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Cyan,
                contentColor = Color.White
            )

        ) {
            Text(text = "Reset")
        }
    }

    }


