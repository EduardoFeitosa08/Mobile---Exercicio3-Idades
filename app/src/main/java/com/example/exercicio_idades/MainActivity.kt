package com.example.exercicio_idades

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.exercicio_idades.ui.theme.Exercicio_IdadesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Exercicio_IdadesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    var idade by remember {
        mutableStateOf(0)
    }
    var isMaiorDeIdade by remember {
        mutableStateOf("")
    }
    Column(
        modifier = modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Qual é a sua idade?",
            fontSize = 32.sp,
            color = Color.Blue
        )
        Text(
            text = "Aperte os botões para informar a sua idade"
        )
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(15.dp)
        )
        Text(
            text = "$idade",
            fontSize = 40.sp
        )
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(15.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(67, 60, 246, 255),
                    contentColor = Color.White
                ),
                onClick = {
                    if (idade <= 0) idade = 0 else idade -= 1

                    if (idade > 18) isMaiorDeIdade = "Você é MAIOR de idade" else isMaiorDeIdade = "Você é MENOR de idade"
                },
                modifier = Modifier
                    .size(50.dp),

                shape = RoundedCornerShape(topStart = 5.dp, topEnd = 5.dp, bottomStart = 5.dp, bottomEnd = 5.dp),

            ) {

                    Text(
                        text = "-",
                        fontSize = 25.sp,
                        textAlign = TextAlign.Center
                    )

            }
            Spacer(
                modifier = Modifier
                    .width(15.dp)
                    .height(15.dp)
            )
            Button(
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(67, 60, 246, 255),
                    contentColor = Color.White
                ),
                onClick = {
                    if (idade >= 180) idade = 180 else idade += 1

                    if (idade > 18) isMaiorDeIdade = "Você é MAIOR de idade" else isMaiorDeIdade = "Você é MENOR de idade"
                },
                modifier = Modifier
                    .size(50.dp),

                shape = RoundedCornerShape(topStart = 5.dp, topEnd = 5.dp, bottomStart = 5.dp, bottomEnd = 5.dp)
            ) {

                Text(
                    text = "+",
                    fontSize = 25.sp,
                    textAlign = TextAlign.Center
                    )
            }
        }
        Spacer(
            modifier = Modifier
                .fillMaxWidth()
                .height(15.dp)
        )
        Text(
            text = if (isMaiorDeIdade != "") isMaiorDeIdade else "Analisando a idade",
            color = Color.Blue,
            fontSize = 25.sp
        )
    }
}