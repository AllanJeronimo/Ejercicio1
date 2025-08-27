package com.example.ejercicio1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ejercicio1.ui.theme.Ejercicio1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Ejercicio1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CertificateScreen(
                        name = "Allan Jair Jerónimo Zambrano",
                        number = 25,
                        course = "Android Development Basics",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CertificateScreen(
    name: String,
    number: Int,
    course: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceAround
    ) {
        // Primera fila:
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.escudo1),
                contentDescription = null,
                modifier = Modifier.size(50.dp)
            )
            Text(
                text = "Alpes Technologies México",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
            Image(
                painter = painterResource(id = R.drawable.escudo2),
                contentDescription = null,
                modifier = Modifier.size(50.dp)

            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Segundo renglón
        Text(
            text = "This certificate is presented to:",
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(80.dp),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter =
                    painterResource(id = R.drawable.fondo1),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize(),
                alpha = 0.3f
            )

            Text(
                text = name,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Cuarto renglón
        Text(
            text = "has completed a $number hours course on",
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )

        // Quinto renglón
        Text(
            text = course,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Sexto renglón
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceAround
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "___________________")
                Text(
                    text = "Ing. Francisco López",
                    fontWeight = FontWeight.Bold
                )
                Text(text = "Director")
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "___________________")
                Text(
                    text = "Ing. David Cortés",
                    fontWeight = FontWeight.Bold
                )
                Text(text = "Coordinator")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CertificatePreview() {
    Ejercicio1Theme {
        CertificateScreen(
            name = "Allan Jair Jerónimo Zambrano",
            number = 10,
            course = "Android Development Basics"
        )
    }
}
