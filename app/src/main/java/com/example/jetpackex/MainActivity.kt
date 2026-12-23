package com.example.jetpackex

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.jetpackex.ui.theme.JetpackexTheme
import com.example.jetpackex.composantes.MyText
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Row(Modifier.padding(top = 20.dp)) {
                MyText("anouar", )
                MyText("youssef",)
            }

        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    JetpackexTheme {
        Greeting("Android")
    }
}



@Composable
fun MyTitre(){
    var s = ""
    for(i in 1..100){
        s+= i.toString()
    }
    var list = arrayListOf<String>("mohammemd","mehdi","hamza")
    Text(list[0],Modifier.padding(40.dp), fontSize = 30.sp)
    Text(list[1],Modifier.padding(60.dp), fontSize = 30.sp)
    Text(list[2],Modifier.padding(80.dp), fontSize = 30.sp)
}




@Composable
fun MyTitre(text : String, modifier : Modifier){
    Text("Connexion à $text",modifier)
}






