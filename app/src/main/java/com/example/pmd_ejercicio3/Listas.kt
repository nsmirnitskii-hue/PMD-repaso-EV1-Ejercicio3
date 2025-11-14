package com.example.pmd_ejercicio3

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun VerListas(navController: NavController, listaPrimos: MutableList<Int>, listaNoPrimos: MutableList<Int>){
    LazyColumn( modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center){
        item {
            listaPrimos.forEach {
                Text(it.toString())
            }
            listaPrimos.forEach {
                Text(it.toString())
            }


            Button({
                listaPrimos.clear()
                listaPrimos.clear()
                navController.navigate("Ejercicio")
            }) { Text("volver") }
        }
    }
}
