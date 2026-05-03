package com.example.lib

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

fun main(){
    println("=== Corrutinas ===")

    //1- RunBLockin, es una corrutina que BLOQUE el hilo prinicpa
    //no se debe de usar en produccion
    corrutinaAsync()

}



fun corrutinaAsync (){
    runBlocking {
        println("Haciendo consulta a la APP")
        val result = async {
            println("Haciendo consulta a la API")
            delay(6000)
            println("Retornando resultado")
            """{ "id": 1, "name": "Maria" } """
        }
        println("El resultado de la peticion es ${result.await()}")
    }
}

fun corrutinaLaunch (){
    runBlocking {
        println("Cargando interfaz grafica...")
        launch (Dispatchers.IO) { //codigo asincrono
            consultaAPI()
        }
        println("La UI sigue cargando mietras termina la corruina")
    }
}

suspend fun consultaAPI(){
    println("Consultando API")
    delay(200)
    println("Todo salio bien")

}