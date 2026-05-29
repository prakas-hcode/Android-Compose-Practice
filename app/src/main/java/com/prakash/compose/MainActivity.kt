package com.prakash.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ComposeCompilerApi
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.prakash.compose.ui.theme.ComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ){
                    infoTec(
                        text = stringResource(R.string.text_comp),
                        desb = stringResource(R.string.text_desc),
                        modifier = Modifier.fillMaxSize()
                    )
                }

            }
        }
    }
}
@Composable
fun infoTec (text: String, desb: String, modifier: Modifier = Modifier)
{
    Column(modifier= modifier)
    {
        Row(modifier = Modifier.weight(1f))
        {
            Column(modifier = Modifier.weight(1f).fillMaxHeight().background(colorResource(R.color.light_lavender))
                .padding(start=16.dp, end=16.dp,top=16.dp, bottom=16.dp),verticalArrangement = Arrangement.Center
                 , horizontalAlignment = Alignment.CenterHorizontally)
            {
                Text(
                    text= text,
                    fontWeight = FontWeight.Bold,
                    modifier= Modifier.padding(bottom= 16.dp)
                )
                Text(
                    text= desb,
                    textAlign = TextAlign.Justify,

                )
            }
            Column(modifier= Modifier.weight(1f).fillMaxHeight().background(colorResource(R.color.pastel_purple))
                .padding(start=16.dp, end=16.dp,top=16.dp, bottom=16.dp),verticalArrangement = Arrangement.Center
                , horizontalAlignment = Alignment.CenterHorizontally)
            {
                Text(
                    text= stringResource(R.string.img_comp),
                    fontWeight = FontWeight.Bold,
                    modifier= Modifier.padding(bottom= 16.dp)
                )
                Text(
                    text= stringResource(R.string.img_desc),
                    textAlign = TextAlign.Justify,
                )
            }

        }
        Row(modifier= Modifier.weight(1f))
        {
            Column(modifier= Modifier.weight(1f).fillMaxHeight().background(colorResource(R.color.periwinkle_purple))
                .padding(start=16.dp, end=16.dp,top=16.dp, bottom=16.dp),verticalArrangement = Arrangement.Center
                ,horizontalAlignment = Alignment.CenterHorizontally)
            {
                Text(
                     text= stringResource(R.string.row_comp),
                    fontWeight = FontWeight.Bold,
                    modifier= Modifier.padding(bottom= 16.dp)
                )
                Text(
                    text= stringResource(R.string.row_desc),
                    textAlign = TextAlign.Justify,

                )
            }
            Column(modifier= Modifier.weight(1f).fillMaxHeight().background(colorResource(R.color.off_white_purple))
                .padding(start=16.dp, end=16.dp,top=16.dp, bottom=16.dp),verticalArrangement = Arrangement.Center
                , horizontalAlignment = Alignment.CenterHorizontally)
            {
                Text(
                    text= stringResource(R.string.col_comp),
                    fontWeight = FontWeight.Bold,
                    modifier= Modifier.padding(bottom= 16.dp)
                )
                Text(
                    text= stringResource(R.string.col_desc),
                    textAlign = TextAlign.Justify,
                )
            }

        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun screenTest()
{
    ComposeTheme{
        infoTec(
            text = stringResource(R.string.text_comp),
            desb = stringResource(R.string.text_desc),
            modifier = Modifier.fillMaxSize(),
        )
    }
}