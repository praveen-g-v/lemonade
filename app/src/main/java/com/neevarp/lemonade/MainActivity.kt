package com.neevarp.lemonade

import android.content.res.Resources
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.neevarp.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                   LemonadeShop()

            }
        }
    }


    @Composable
    @Preview
    fun LemonadeShop(){
        Box(modifier=Modifier.fillMaxSize()){
            Column(modifier=Modifier.fillMaxSize(),Arrangement.Top) {
                Row(modifier = Modifier.fillMaxWidth().height(60.dp).background(Color(0,255,0)),Arrangement.Center,Alignment.CenterVertically) {
                    Text(
                        text=stringResource(R.string.app_name),
                        fontSize = 36.sp,
                        fontStyle = FontStyle.Italic,
                        fontFamily = FontFamily.Serif,
                        color = Color(255,255,255)
                    )
                }

            }
            LoadLemonade()
        }

    }

    @Composable
    fun LoadLemonade(){
        var currStep by remember { mutableIntStateOf(1) }
        var imageDesc:String =when(currStep){
            1 -> stringResource(R.string.lemon_tree)
            2 -> stringResource(R.string.lemon)
            3 -> stringResource(R.string.glass_of_lemonade)
            4 -> stringResource(R.string.empty_glass)
            else -> "NotFound"
        }
        var imageResources =
            when(currStep){
                1 -> R.drawable.lemon_tree
                2 -> R.drawable.lemon_squeeze
                3 -> R.drawable.lemon_drink
                4 -> R.drawable.lemon_restart
                else -> R.drawable.ic_launcher_foreground
            }

        var textBottom = when(currStep){
            1 -> stringResource(R.string.lemonade_process_1)
            2 -> stringResource(R.string.lemonade_process_2)
            3 -> stringResource(R.string.lemonade_process_3)
            4 -> stringResource(R.string.lemonade_process_4)
            else -> " No lemonade process Error"
        }
        Column  (modifier = Modifier.fillMaxSize().clickable(onClick = {
            if(currStep==2){
                if((1..8).random()==2){
                    currStep++
                }
            }
            else{
                currStep = if (currStep + 1 > 4) 1 else currStep + 1
            }
        }),Arrangement.Center,Alignment.CenterHorizontally) {

            Image(
                painter = painterResource( imageResources),
                contentDescription = imageDesc
            )
            Spacer(modifier = Modifier.height(25.dp))
            Text(
                text = textBottom,
                modifier=Modifier.padding(20.dp),
                fontSize = 35.sp,
                lineHeight = 50.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Medium,
                fontFamily = FontFamily.SansSerif
//                color = Color(255,255,255)
            )

        }
    }
}

