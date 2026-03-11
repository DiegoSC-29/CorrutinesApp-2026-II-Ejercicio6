package com.rh.corrutinesapp_2026_ii.viewmodel

import android.util.Log.i
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    var resultState by mutableStateOf("")
        private set
    var countTime by mutableStateOf(0)
        private set

    var countTime2 by mutableStateOf(0)
        private set

    private var job: Job? = null // Referencia al proceso

    // Primer contador
    private suspend fun iniciarContador1() {
        for (i in 1..10) {
            countTime = i
            delay(1000)
        }
    }

    // Segudno Contador
    private suspend fun iniciarContador2() {
        for (i in 1..10) {
            countTime2 = i
            delay(1000)
        }
    }

    // Contadores de forma síncrona
    fun contadoresSincronos() {
        job = viewModelScope.launch {
            iniciarContador1()
            iniciarContador2()
            resultState = "Finalizado"
        }
    }

    fun canelarContadores() {
        job?.cancel()
        resultState = "Cancelado"
    }


    /*
    var terminaContador = false
    // Función Asíncrona
    fun fetchData(){
        //Es para procesos Composables
        val job2 = viewModelScope.launch {
            delay(5000)
            resultState = "Respuesta obtenida de la Web"
        }

        val job1 = viewModelScope.launch {
            for (i in 1 ..10){
                countTime = i
                delay(1000)
                if(i==10){
                    terminaContador = true
                }
            }
        }
        if(terminaContador){
            job1.cancel()
            //job2.cancel()
        }
    }
    */
}
    //Función Sincrona
    /*
    fun bloqueoApp(){
        Thread.sleep(5000)
        resultState = "Respuesta obtenida de la Web"

    }*/
