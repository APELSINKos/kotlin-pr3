package com.example.kotlinpr3

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlinpr3.ui.theme.KotlinPR3Theme

// Task 2: showcase for custom color scheme, Montserrat typography, and AppShapes
@Composable
fun ThemeShowcase(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Пользовательская тема",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Шрифт Montserrat, палитра Material Theme Builder и формы AppShapes",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Форма medium (асимметричные углы)",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "Используется для карточек в списке заданий",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(
                    onClick = {},
                    shape = MaterialTheme.shapes.small
                ) {
                    Text("Форма small", style = MaterialTheme.typography.labelLarge)
                }
                Button(
                    onClick = {},
                    shape = MaterialTheme.shapes.large
                ) {
                    Text("Форма large", style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@Preview(name = "Light Theme", showBackground = true)
@Composable
fun LightThemeShowcasePreview() {
    KotlinPR3Theme(darkTheme = false) {
        ThemeShowcase()
    }
}

@Preview(name = "Dark Theme", showBackground = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun DarkThemeShowcasePreview() {
    KotlinPR3Theme(darkTheme = true) {
        ThemeShowcase()
    }
}
