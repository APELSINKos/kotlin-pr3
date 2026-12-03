package com.example.kotlinpr3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlinpr3.ui.theme.KotlinPR3Theme

// Task 6: adaptive UI reacting to WindowWidthSizeClass
data class TopicItem(
    val id: Int,
    val title: String,
    val summary: String,
    val details: String
)

private val sampleTopics = listOf(
    TopicItem(
        1,
        "LazyColumn",
        "Ленивые списки в Compose",
        "Компонует и размещает только видимые на экране элементы, обеспечивая плавную прокрутку больших коллекций."
    ),
    TopicItem(
        2,
        "Material 3 Theme",
        "Цвета, типографика и формы",
        "Позволяет централизованно задавать светлую и тёмную палитры, пользовательские шрифты и скругления компонентов."
    ),
    TopicItem(
        3,
        "ViewModel",
        "Хранение состояния UI",
        "Переживает повороты экрана и другие изменения конфигурации, отделяя управление данными от Activity."
    ),
    TopicItem(
        4,
        "Navigation Compose",
        "Навигация между экранами",
        "Декларативный граф маршрутов в NavHost и управление переходами через NavHostController."
    ),
    TopicItem(
        5,
        "Clean Architecture",
        "Слои Data, Domain, Presentation",
        "Изолирует бизнес-логику в независимом слое Domain и упрощает модульное тестирование."
    )
)

class AdaptiveActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val windowSizeClass = calculateWindowSizeClass(this)
            KotlinPR3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AdaptiveScreen(
                        windowSize = windowSizeClass.widthSizeClass,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun AdaptiveScreen(
    windowSize: WindowWidthSizeClass,
    modifier: Modifier = Modifier
) {
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            // Single-column layout for compact phone screens
            CompactTopicList(
                topics = sampleTopics,
                selectedIndex = selectedIndex,
                onSelect = { selectedIndex = it },
                modifier = modifier
            )
        }

        WindowWidthSizeClass.Medium,
        WindowWidthSizeClass.Expanded -> {
            // Two-column master-detail layout for medium/expanded screens
            TwoColumnTopicLayout(
                topics = sampleTopics,
                selectedIndex = selectedIndex,
                onSelect = { selectedIndex = it },
                modifier = modifier
            )
        }

        else -> {
            CompactTopicList(
                topics = sampleTopics,
                selectedIndex = selectedIndex,
                onSelect = { selectedIndex = it },
                modifier = modifier
            )
        }
    }
}

@Composable
private fun CompactTopicList(
    topics: List<TopicItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item(key = "header_compact") {
            Text(
                text = "Компактный режим (1 колонка)",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }
        itemsIndexed(topics, key = { _, topic -> topic.id }) { index, topic ->
            val isSelected = index == selectedIndex
            TopicCard(
                topic = topic,
                isSelected = isSelected,
                showFullDetails = isSelected,
                onClick = { onSelect(index) }
            )
        }
    }
}

@Composable
private fun TwoColumnTopicLayout(
    topics: List<TopicItem>,
    selectedIndex: Int,
    onSelect: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val currentTopic = topics.getOrElse(selectedIndex) { topics.first() }
    Row(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item(key = "header_expanded") {
                Text(
                    text = "Расширенный режим (2 колонки)",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            itemsIndexed(topics, key = { _, topic -> topic.id }) { index, topic ->
                TopicCard(
                    topic = topic,
                    isSelected = index == selectedIndex,
                    showFullDetails = false,
                    onClick = { onSelect(index) }
                )
            }
        }

        Card(
            modifier = Modifier
                .weight(1.2f)
                .fillMaxHeight(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(24.dp)
            ) {
                Text(
                    text = currentTopic.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = currentTopic.summary,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = currentTopic.details,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}

@Composable
private fun TopicCard(
    topic: TopicItem,
    isSelected: Boolean,
    showFullDetails: Boolean,
    onClick: () -> Unit
) {
    val containerColor = if (isSelected) {
        MaterialTheme.colorScheme.primaryContainer
    } else {
        MaterialTheme.colorScheme.secondaryContainer
    }
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(containerColor = containerColor)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = topic.title,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = topic.summary,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (showFullDetails) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = topic.details,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
    }
}

@Preview(name = "Compact Phone", showBackground = true, widthDp = 411, heightDp = 891)
@Composable
fun AdaptiveCompactPreview() {
    KotlinPR3Theme {
        AdaptiveScreen(windowSize = WindowWidthSizeClass.Compact)
    }
}

@Preview(name = "Expanded Tablet", showBackground = true, widthDp = 960, heightDp = 600)
@Composable
fun AdaptiveExpandedPreview() {
    KotlinPR3Theme {
        AdaptiveScreen(windowSize = WindowWidthSizeClass.Expanded)
    }
}
