package com.example.jetpackex.composantes

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MyText(text : String = "",padding : Int = 20, size : Int = 14){
    Text(text,Modifier.padding(padding.dp), fontSize = size.sp, color = Color.Blue)
}
