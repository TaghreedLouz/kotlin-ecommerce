package com.example.fainal_compose_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay


@Composable
fun SplashScreen(onSplashFinished: () -> Unit) {

    LaunchedEffect(Unit) {
        delay(2000)
        onSplashFinished()
    }

    Box(
        modifier         = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3EDE0)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter            = painterResource(id = R.drawable.logo),
            contentDescription = "Logo",
            modifier           = Modifier.size(300.dp)
        )
    }
}