package com.example.kotlinpr3

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.kotlinpr3.ui.theme.KotlinPR3Theme

// Task 1: scrollable list with LazyColumn and custom Card items
data class TravelCard(
    val id: Int,
    @DrawableRes val imageResource: Int,
    val title: String,
    val description: String
)

val travelCards = listOf(
    TravelCard(
        1,
        R.drawable.card_baikal,
        "Озеро Байкал",
        "Самое глубокое пресноводное озеро планеты с кристально чистой водой и скалистыми берегами."
    ),
    TravelCard(
        2,
        R.drawable.card_altai,
        "Горный Алтай",
        "Бирюзовая река Катунь, хвойные леса и живописные горные перевалы Сибири."
    ),
    TravelCard(
        3,
        R.drawable.card_kamchatka,
        "Камчатка",
        "Край действующих вулканов, горячих источников и долин гейзеров у Тихого океана."
    ),
    TravelCard(
        4,
        R.drawable.card_karelia,
        "Карелия",
        "Тысячи северных озёр, гранитные скалы и вековые сосновые боры."
    ),
    TravelCard(
        5,
        R.drawable.card_elbrus,
        "Эльбрус",
        "Двуглавая снежная вершина Кавказа и самая высокая горная точка Европы."
    ),
    TravelCard(
        6,
        R.drawable.card_curonian,
        "Куршская коса",
        "Высокие песчаные дюны, сосновый лес и берег Балтийского моря."
    ),
    TravelCard(
        7,
        R.drawable.card_spb,
        "Санкт-Петербург",
        "Исторические каналы, разводные мосты и классическая архитектура северной столицы."
    ),
    TravelCard(
        8,
        R.drawable.card_kazan,
        "Казань",
        "Белокаменный кремль на берегу Волги и гармоничное сочетание культур."
    )
)

@Composable
fun TravelCardList(
    modifier: Modifier = Modifier,
    cards: List<TravelCard> = travelCards
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items = cards, key = { it.id }) { item ->
            TravelCardItem(card = item)
        }
    }
}

@Composable
fun TravelCardItem(
    card: TravelCard,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = card.imageResource),
                contentDescription = card.title,
                modifier = Modifier
                    .size(96.dp)
                    .clip(MaterialTheme.shapes.small),
                contentScale = ContentScale.Crop
            )
            Column(
                modifier = Modifier
                    .padding(start = 16.dp)
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = card.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSecondaryContainer
                )
                Text(
                    text = card.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun TravelCardListPreview() {
    KotlinPR3Theme {
        TravelCardList()
    }
}
