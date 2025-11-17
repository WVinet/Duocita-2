package com.example.duocita.view.screen.components

import android.graphics.drawable.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.example.duocita.ui.theme.Black000000
import com.example.duocita.ui.theme.YellowFFFD69
import org.w3c.dom.Text

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OutlinedFieldComponent(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String,
    modifier: Modifier = Modifier

){
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = {Text(placeholder)},
        singleLine = true,
        modifier = modifier
    )
}

@Composable
fun NextFloatButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,

) {
    FloatingActionButton (
        onClick = onClick,
        modifier = modifier

    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
            contentDescription = "Siguiente",

        )
    }
}

@Composable
fun IconBackComponent(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    IconButton (
        onClick = onClick,
        modifier = modifier
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
            contentDescription = "Volver"
        )
    }
}

@Composable
fun ButtonInterestedComponent(
    text: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier= Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = YellowFFFD69,
            contentColor = Black000000
        )
    ){
        Text(
            text = text,
            color = if (isSelected) Color.White else Color.Black)
    }
}