package com.example.pmd_ejercicio3

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.pmd_ejercicio3.ui.theme.PMD_Ejercicio3Theme
import kotlin.collections.mutableListOf

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PMD_Ejercicio3Theme {
                Ruta()
            }
        }
    }
}
@Composable
fun Ruta(){
    var listaPrimos = remember { mutableStateListOf<Int>() }
    var listaNoPrimos = remember { mutableStateListOf<Int>() }
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "Ejercicio"){
        composable("Ejercicio") { ejercicio3(navController, listaPrimos, listaNoPrimos) }
        composable("Vista") { VerListas(navController, listaPrimos, listaNoPrimos) }
    }
}
@Composable
fun ejercicio3(navController: NavController, listaPrimos: MutableList<Int>, listaNoPrimos: MutableList<Int>){
var numero by remember{ mutableStateOf("") }
    val context = LocalContext.current


    Column(modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

            Text("Indroduci numero")
            OutlinedTextField(
                value = numero,
                onValueChange ={ newNumero ->
                    numero = newNumero},
                label = {Text("numero")}
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button({
                var numeroInt = numero.toInt()
                if(esPrimo(numeroInt)){
                    listaPrimos.add(numeroInt)
                    Toast.makeText(context,"Numero: $numeroInt se ha insertado a la losta de Primos", Toast.LENGTH_LONG).show()
                }else{
                    listaNoPrimos.add(numeroInt)
                    Toast.makeText(context,"Numero: $numeroInt se ha insertado a la losta de no Primos", Toast.LENGTH_LONG).show()
                }
            }) {Text("insertar numero") }
            Spacer(modifier = Modifier.height(8.dp))
            Button({
                navController.navigate("Vista")
            }) {Text("ver listas") }

    }
}

fun esPrimo(numero: Int): Boolean {
    if (numero <= 1) return false
    if (numero == 2) return true
    if (numero % 2 == 0) return false

    for (i in 3..Math.sqrt(numero.toDouble()).toInt() step 2) {
        if (numero % i == 0) return false
    }

    return true
}