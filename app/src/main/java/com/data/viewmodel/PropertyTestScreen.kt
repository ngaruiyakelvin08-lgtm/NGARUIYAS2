package com.data.viewmodel

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun PropertyTestScreen() {

    val viewModel = remember {
        PropertyViewModel()
    }

    val properties by viewModel.properties.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadProperties()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,

        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Firebase Property Test"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        Button(
            onClick = {
                viewModel.loadProperties()
            },
            enabled = !isLoading
        ) {
            Text(
                text = "LOAD PROPERTIES"
            )
        }

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        if (isLoading) {

            CircularProgressIndicator()

            Spacer(
                modifier = Modifier.height(12.dp)
            )
        }

        Text(
            text = "Properties found: ${properties.size}"
        )

        Spacer(
            modifier = Modifier.height(16.dp)
        )

        properties.forEach { property ->

            Text(
                text = property.title
            )

            Text(
                text = property.location
            )

            Text(
                text = property.price
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )
        }

        if (error != null) {

            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = error ?: "Unknown error"
            )
        }
    }
}