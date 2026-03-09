package com.nomedaempresa.gerenciador_idade

import android.R
import android.R.attr.contentDescription
import android.R.attr.onClick
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Button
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
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nomedaempresa.gerenciador_idade.ui.theme.GerenciadorIdadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GerenciadorIdadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    GerenciadorIdadeScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun GerenciadorIdadeScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        //Variaveis de Estado
        var idade by remember {
            mutableStateOf(17)
        }


        Text(
            text = "Qual é a sua Idade?",
            color = Color.Blue,
            fontSize = 20.sp

        )

        Row() {
            Text(text = "Aperte os botões para informar a sua idade")
        }

        Row() {
            Text("${idade}")
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            //Botão --
            Button(
                onClick = {
                    idade--
                },
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.Blue,
                    containerColor = Color.Blue
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowDown,
                    contentDescription = "Reduzir",
                    tint = Color.White,


                )
            }


            // Botão ++
            Button(
                onClick = {
                    idade++
                },
                colors = ButtonDefaults.buttonColors(
                    contentColor = Color.Blue,
                    containerColor = Color.Blue
                ),
                shape = RoundedCornerShape(10.dp)


            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowUp,
                    contentDescription = "Reduzir",
                    tint = Color.White

                )
            }



        } //Row Buttons

        Row() {
            if (idade >= 18){
                Text("Voce é MAIOR de Idade")

            } else if (idade <= 0){
                idade = 0
            } else {
                Text("Voce é menor de Idade")
            }
        }
    }
}