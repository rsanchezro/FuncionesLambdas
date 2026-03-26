package com.example.funcioneslambdas

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.RadioButton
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.funcioneslambdas.ui.theme.FuncionesLambdasTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FuncionesLambdasTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { margeninterno ->
                        Pantalla(Modifier.padding(margeninterno))
                }
            }
        }
    }
}

@Composable
fun Pantalla(modificador:Modifier) {
    LocalContext.current
    //Defino una función
    val funcion_esprimo:(Int)->Boolean={ numero->
        var es_primo=true
        //Algoritmo para averiguar si un numero es primo
        var i=2
        while(es_primo && i<(numero/2))
        {
            es_primo=(numero%i!=0)
            i++
        }

     /*
     for(i in 2..(numero/2))
       {
           es_primo=(numero%i!=0)
           if(!es_primo) break
       }*/
        es_primo
    }

    //Invoco a la funcion es primo
    funcion_esprimo(33)


    //Generamos un array de aleatorios
    Log.i("Pantalla","Se repinta pantalla")

    val arrayaleatorios=remember { IntArray(10){(0..1000).random()} }
    var arrayfiltrado by remember { mutableStateOf(IntArray(0)) }

    var seleccionado by remember ({ mutableStateOf(0) })






    Column(
        modifier =modificador
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        // Texto superior
        Text(text = "${arrayaleatorios.joinToString() }")

        Spacer(modifier = Modifier.height(16.dp))
        Column(modifier = Modifier.wrapContentSize(), horizontalAlignment = Alignment.Start) {
            // RadioButton 1
            Row(

                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = (seleccionado==0) ,
                    onClick = {seleccionado=0}
                )
                Text(text = "Filtra_primos")
            }

            // RadioButton 2
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = (seleccionado==1),
                    onClick = { seleccionado=1}
                )
                Text(text = "Filtra_magicos")
            }

            // RadioButton 3
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(
                    selected = seleccionado==2,
                    onClick = { seleccionado=2}
                )
                Text(text = "Filtra_capicuas")
            }
        }
        Spacer(modifier = Modifier.height(64.dp))

        // Botón
        Button(onClick = {
            //FILTRO en funcion del Radio Button seleccionado
            when(seleccionado)
            {
                0-> arrayfiltrado=filtrar_numeros(arrayaleatorios)
                { numero->
                    var es_primo=true
                    //Algoritmo para averiguar si un numero es primo
                    var i=2
                    while(es_primo && i<(numero/2))
                    {
                        es_primo=(numero%i!=0)
                        i++
                    }
                    es_primo
                }
                1-> arrayfiltrado=filtrar_numeros(arrayaleatorios)
                {numero->
                 //Funcion que debe comprobar si numero es magico
                 //Declaro variable para almacenar el cubo del numero
                    var cubo=Math.pow(numero.toDouble() ,3.toDouble()).toInt()
                    var sum_cubo=0
                    //Calcular la suma de los digitos del cubo
                    while(cubo!=0)
                    {
                        //Separo un digito del numero
                        sum_cubo+=(cubo%10)
                        //Actualizo cociente
                        cubo/=10
                    }
                (sum_cubo==numero)


                }
                2-> arrayfiltrado=filtrar_numeros(arrayaleatorios)
                {numero->
                    //Dar la vuelta a las cifras
                    var numero_alreves=numero.toString().reversed().toInt()
                    (numero==numero_alreves)
                }
            }





        }) {
            Text(text = "FILTRAR")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Texto inferior
        Text(text = "Array filtrado:${arrayfiltrado.joinToString()}")
    }
}

fun filtrar_numeros(numeros: IntArray,filtro:(Int)->Boolean): IntArray
{ //Declaro una lista para ir almacenando los numeros del array que cumplen
    //con el filtro
    var lista_resultado=mutableListOf<Int>()
    //Recorro el array numeros y escojo de esa lista de numeros los que al
    //pasarles el filtro devuelvan true
    for(elemento in numeros)
    { //Si el elemento del array cumple con el filtro lo
        //añado a la lista resultado
        if(filtro(elemento)==true)
        {
            lista_resultado.add(elemento)
        }
    }
   return lista_resultado.toIntArray()
}

@Preview
@Composable
fun pantallaPreview()
{
    Scaffold(modifier = Modifier.fillMaxSize()) { margen ->
        Pantalla(Modifier.padding(top=16.dp))
    }
}
