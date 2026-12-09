package com.example.zd5_laptev.ui.screens

import android.content.Intent
import android.content.res.Configuration
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.zd5_laptev.DarkColors
import com.example.zd5_laptev.LightColors
import com.example.zd5_laptev.SharpShapes
import com.example.zd5_laptev.data.Marketplace
import com.example.zd5_laptev.data.MarketplaceRepository

//экран деталей маркетплейса
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    marketplace: Marketplace?,
    navController: NavHostController
) {
    val context = LocalContext.current

    Scaffold(
        contentWindowInsets = WindowInsets.safeDrawing,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Детали маркетплейса",
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Назад"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (marketplace == null) {
                Text(
                    text = "Маркетплейс не найден",
                    style = MaterialTheme.typography.titleMedium
                )
            } else {
                Text(
                    text = marketplace.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RectangleShape,
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        DetailInfoRow(label = "Категория", value = marketplace.category)
                        DetailInfoRow(label = "Срок доставки", value = marketplace.deliverySpeed)
                        DetailInfoRow(label = "Рейтинг", value = marketplace.rating)
                        DetailInfoRow(label = "Комиссия продавцам", value = marketplace.commission)
                        DetailInfoRow(label = "Телефон поддержки", value = marketplace.supportPhone)
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Описание площадки",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = marketplace.description,
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = {
                        val dialIntent = Intent(
                            Intent.ACTION_DIAL,
                            Uri.parse("tel:${marketplace.supportPhone}")
                        )
                        context.startActivity(dialIntent)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RectangleShape
                ) {
                    Icon(
                        imageVector = Icons.Default.Call,
                        contentDescription = "Позвонить"
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Позвонить в поддержку")
                }
            }
        }
    }
}

//строка характеристики маркетплейса
@Composable
fun DetailInfoRow(label: String, value: String) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Medium
        )
    }
}

//предпросмотр деталей в светлой теме
@Preview(showBackground = true, name = "Детали (Светлая тема)")
@Composable
fun DetailScreenLightPreview() {
    MaterialTheme(colorScheme = LightColors, shapes = SharpShapes) {
        DetailScreen(
            marketplace = MarketplaceRepository.marketplaces.first(),
            navController = rememberNavController()
        )
    }
}

//предпросмотр деталей в тёмной теме
@Preview(
    showBackground = true,
    name = "Детали (Тёмная тема)",
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun DetailScreenDarkPreview() {
    MaterialTheme(colorScheme = DarkColors, shapes = SharpShapes) {
        DetailScreen(
            marketplace = MarketplaceRepository.marketplaces.first(),
            navController = rememberNavController()
        )
    }
}
