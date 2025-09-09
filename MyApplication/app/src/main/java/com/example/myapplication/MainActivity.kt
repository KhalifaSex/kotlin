    package com.example.myapplication

    import android.os.Bundle
    import androidx.activity.ComponentActivity
    import androidx.activity.compose.setContent
    import androidx.activity.enableEdgeToEdge
    import androidx.compose.foundation.layout.Arrangement
    import androidx.compose.foundation.layout.Column
    import androidx.compose.foundation.layout.ColumnScope
    import androidx.compose.foundation.layout.fillMaxSize
    import androidx.compose.foundation.layout.fillMaxWidth
    import androidx.compose.foundation.layout.padding
    import androidx.compose.material3.Button
    import androidx.compose.material3.OutlinedTextField
    import androidx.compose.material3.Scaffold
    import androidx.compose.material3.Text
    import androidx.compose.runtime.Composable
    import androidx.compose.runtime.getValue
    import androidx.compose.runtime.internal.rememberComposableLambdaN
    import androidx.compose.runtime.mutableStateOf
    import androidx.compose.runtime.remember
    import androidx.compose.runtime.setValue
    import androidx.compose.ui.Alignment
    import androidx.compose.ui.Modifier
    import androidx.compose.ui.graphics.Color
    import androidx.compose.ui.graphics.Outline
    import androidx.compose.ui.text.font.FontWeight
    import androidx.compose.ui.text.style.TextAlign
    import androidx.compose.ui.tooling.preview.Preview
    import androidx.compose.ui.unit.dp
    import com.example.myapplication.ui.theme.MyApplicationTheme
    import kotlin.Byte.Companion.SIZE_BITS
    import kotlin.Byte.Companion.SIZE_BYTES

    class MainActivity : ComponentActivity() {
        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)

            enableEdgeToEdge()

            setContent {
                MyApplicationTheme {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        Greeting(
                            name = "Mi Primer Proyecto",
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }


    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Column(modifier = modifier.padding(20.dp)) {

            Text(
                text= "$name",
                textAlign = TextAlign.Center,
                color =Color.Green,
                fontWeight = FontWeight.Bold
            )
        }
        Column(
            modifier= Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){

            val pulgadas: Double=2.54
            var calculo_pulgadas by remember { mutableStateOf(value = "") }
            var resultado_centimetros by remember{ mutableStateOf(value = "")}

            OutlinedTextField(
                value=calculo_pulgadas,
                onValueChange={calculo_pulgadas=it},
                label = {
                    Text(text="medida en pulgadas")
                },
                modifier= Modifier
                    .fillMaxWidth()
                    .padding(all = 10.dp),
                singleLine = true
            )
            Button(
                onClick = {
                    resultado_centimetros=(calculo_pulgadas+pulgadas)
                },
                modifier=modifier
                    .padding(10.dp),
            ) {
                Text("Calcular")
            }

            Text(
                text="De pulgadas : $calculo_pulgadas" + " a centimetros $resultado_centimetros",
                color=Color.Blue

            )
            Text(
                text = "segundo ejercicio"
            )

            var radio: Double = 23.0
            var longitud: Double = 0.0
            var area: Double = 0.0

            longitud = kotlin.math.PI * radio * 2
            area = longitud * kotlin.math.PI

            Text(
                text = "Mostrando Resultado $longitud y el radio es $area",
                color = Color.Magenta
            )
            //realizar un proyecto que me permita ingresar
            //3 numeros y me devuelva el promedio

            //declaramos las notas y el resultado del promedio
            var nota1 by remember { mutableStateOf("") }
            var nota2 by remember { mutableStateOf("") }
            var nota3 by remember { mutableStateOf("") }
            var promedio by remember { mutableStateOf("") }

            //campo de texto para nota 1
            OutlinedTextField(
                value=nota1,
                onValueChange = {nota1=it},
                label = {Text(text="nota1")},
                modifier= Modifier
                    .fillMaxWidth()
                    .padding(8.dp)

            )
            //campo para nota 2 (copiar y remplazar codigo de nota 1)
            OutlinedTextField(
                value=nota2,
                onValueChange = {nota2=it},
                label = {Text(text="nota3")},
                modifier= Modifier
                    .fillMaxWidth()
                    .padding(8.dp)

            )
            //campo para nota 3 (mismo proceso)
            OutlinedTextField(
                value=nota3,
                onValueChange = {nota3=it},
                label = {Text(text="nota3")},
                modifier= Modifier
                    .fillMaxWidth()
                    .padding(8.dp)

            )
            //creamos un boton que calcula el promedio
            Button(
                onClick = {
                    val n1 = nota1.toDoubleOrNull()
                    val n2 = nota2.toDoubleOrNull()
                    val n3 = nota3.toDoubleOrNull()

                    if (n1 != null && n2 != null && n3 != null) {
                        val resultado = (n1 + n2 + n3) / 3
                        promedio = resultado.toString()
                    } else {
                        promedio = "Ingrese valores válidos"
                    }
                }

            ) { Text(text="calcular Promedio")}
            Text(
                text ="promedio: $promedio",
                modifier= Modifier.padding(8.dp)
            )
        }
    }
    @@Composable
    fun Greetings(name: String, modifier: Modifier = Modifier) {
        // Primera columna: uso de if
        Column(modifier = modifier.padding(20.dp)) {
            Text(text = "Usando If")

            val divisor: Int = 2
            val dividendo = 13

            if (dividendo % divisor == 0) {
                Text(text = "El dividendo $dividendo es par")
            } else {
                Text(text = "El dividendo $dividendo es impar")
            }
        }

        Column(modifier = modifier.padding(100.dp)) {
            Text(text = "Usando When")

            val numero: Int = 5
            when (numero) {
                1 -> Text(text = "El número es 1")
                2 -> Text(text = "El número es 2")
                3 -> Text(text = "El número es 3")
                4 -> Text(text = "El número es 4")
                5 -> Text(text = "El número es 5")
                else -> Text(text = "Ningún número se cumplió")
            }
        }

        // LazyColumn: uso de while dentro de un item
        LazyColumn(modifier = modifier.padding(120.dp)) {
            item {
                Text(text = "Trabajando con el LazyColumn")
            }

            item {
                Text(text = "While:")
                var num = 1
                Column {
                    while (num <= 20) {
                        Text(text = "Número: $num")
                        num=num+1
                    }
                }
                item {
                    Text(text = "do:")
                    var num = 1
                    Column {
                        while (num <= 20) {
                            Text(text = "Número: $num")
                            num=num+1
                        }
                    }

            }
        }
    }



    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        MyApplicationTheme {
            Greeting("Android")
        }
    }


