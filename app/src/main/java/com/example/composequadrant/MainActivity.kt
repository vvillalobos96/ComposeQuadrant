package com.example.composequadrant

import android.os.Bundle
import android.provider.Settings.Global.getString
import android.text.style.BackgroundColorSpan
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composequadrant.ui.theme.ComposeQuadrantTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            ComposeQuadrantTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){CompLayout(

                    )
                }
            }
        }
    }
}

@Composable
fun CompText(head: String, body: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        Text(
            text = head,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Text(
            text = body,
            textAlign = TextAlign.Justify
        )
    }
}

@Composable
fun CompLayout(){
    Column(
        Modifier.fillMaxWidth()
    ) {
        Row(
            Modifier.weight(1f)
        ) {
            CompText(
                head = stringResource(R.string.head1),
                body = stringResource(R.string.bod1),
                modifier = Modifier.weight(1f)
                    .background(Color(0xFFEADDFF))
            )
            CompText(
                head = stringResource(R.string.head2),
                body = stringResource(R.string.bod2),
                modifier = Modifier.weight(1f)
                    .background(Color(0xFFD0BCFF))
            )
        }
        Row(
            Modifier.weight(1f)
        ) {
            CompText(
                head = stringResource(R.string.head3),
                body = stringResource(R.string.bod3),
                modifier = Modifier.weight(1f)
                    .background(Color(0xFFB69DF8))
            )
            CompText(
                head = stringResource(R.string.head4),
                body = stringResource(R.string.bod4),
                modifier = Modifier.weight(1f)
                    .background(Color(0xFFF6EDFF))
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ComposeQuadrantTheme {
        CompLayout(

        )
    }
}