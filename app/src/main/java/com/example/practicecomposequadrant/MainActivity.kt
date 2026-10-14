package com.example.practicecomposequadrant

import android.os.Bundle
import android.text.Layout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.practicecomposequadrant.ui.theme.PracticeComposeQuadrantTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticeComposeQuadrantTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val screenTexts = ScreenTexts("Text composable",
                        "Displays text and follows the recommended Material Design guidelines.",
                        "Image composable",
                        "Creates a composable that lays out and draws a given Painter class object.",
                        "Row composable",
                        "A layout composable that places its children in a horizontal sequence.",
                        "Column composable",
                        "A layout composable that places its children in a vertical sequence."
                        )
                    ComposeQuadrant(screenTexts, Modifier.padding(innerPadding))
                }
            }
        }
    }
}

class ScreenTexts(
    val firstHeader:String,
    val firstRowFirstColumn: String,

    val secondHeader:String,
    val firstRowSecondColumn:String,

    val thirdHeader:String,
    val secondRowFirstColumn: String,

    val fourthHeader:String,
    val secondRowSecondColumn:String
)


@Composable
fun ComposeQuadrant(texts: ScreenTexts, modifier: Modifier = Modifier){
    with(texts){
        Column(
            modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.Center,
            ) {
            Row(horizontalArrangement = Arrangement.Center,
                modifier = Modifier.weight(1f)) {
                Column(
                    Modifier.weight(1f).fillMaxSize().background(color = Color((0xFFEADDFF))).padding(16.dp),
                    verticalArrangement = Arrangement.Center
                    ){
                    Text(
                        text = firstHeader,
                        fontWeight = FontWeight.Bold,
                        modifier = modifier.padding(16.dp)

                    )
                    Text(
                        text = firstRowFirstColumn,
                        textAlign = TextAlign.Justify
                    )
                }

                Column(Modifier.weight(1f).fillMaxSize().background(color = Color((0xFFD0BCFF))).padding(16.dp),
                    verticalArrangement = Arrangement.Center){
                    Text(
                        text = secondHeader,
                        fontWeight = FontWeight.Bold,
                        modifier = modifier.padding(16.dp)
                    )
                    Text(
                        text  = firstRowSecondColumn,
                        textAlign = TextAlign.Justify
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.Center,
                modifier = Modifier.weight(1f)) {
                Column(Modifier.weight(1f).fillMaxSize().background(color = Color(((0xFFB69DF8)))).padding(16.dp),
                    verticalArrangement = Arrangement.Center){
                    Text(
                        text = thirdHeader,
                        fontWeight = FontWeight.Bold,
                        modifier = modifier.padding(16.dp)
                    )
                    Text(
                        text = secondRowFirstColumn,
                        textAlign = TextAlign.Justify
                    )

                }
                Column(Modifier.weight(1f).fillMaxSize().background(color=Color(0xFFF6EDFF)).padding(16.dp),
                    verticalArrangement = Arrangement.Center){
                    Text(
                        text = fourthHeader,
                        fontWeight = FontWeight.Bold,
                        modifier = modifier.padding(16.dp)

                    )
                    Text(
                        text = secondRowSecondColumn,
                        textAlign = TextAlign.Justify
                    )
                }
            }
        }
    }
}
