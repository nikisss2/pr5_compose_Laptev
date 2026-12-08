package com.example.zd5_laptev.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.zd5_laptev.DarkColors
import com.example.zd5_laptev.LightColors
import com.example.zd5_laptev.SharpShapes
import com.example.zd5_laptev.data.Specialty

//экран деталей специальности
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    specialty: Specialty?,
    navController: NavHostController
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Детали специальности",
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
            if (specialty == null) {
                Text(
                    text = "Специальность не найдена",
                    style = MaterialTheme.typography.titleMedium
                )
            } else {
                Text(
                    text = specialty.title,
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
                        DetailInfoRow(label = "Код специальности", value = specialty.code)
                        DetailInfoRow(label = "Квалификация", value = specialty.qualification)
                        DetailInfoRow(label = "Срок обучения", value = specialty.duration)
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = "Описание специальности",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = specialty.description,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }
}

//строка характеристики на экране деталей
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
    val sample = Specialty(
        id = 1,
        title = "Информационные системы и программирование",
        description = "Разработка и сопровождение программного обеспечения, баз данных и мобильных приложений.",
        code = "09.02.07",
        duration = "3 года 10 месяцев",
        qualification = "Программист"
    )
    MaterialTheme(colorScheme = LightColors, shapes = SharpShapes) {
        DetailScreen(specialty = sample, navController = rememberNavController())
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
    val sample = Specialty(
        id = 1,
        title = "Информационные системы и программирование",
        description = "Разработка и сопровождение программного обеспечения, баз данных и мобильных приложений.",
        code = "09.02.07",
        duration = "3 года 10 месяцев",
        qualification = "Программист"
    )
    MaterialTheme(colorScheme = DarkColors, shapes = SharpShapes) {
        DetailScreen(specialty = sample, navController = rememberNavController())
    }
}
