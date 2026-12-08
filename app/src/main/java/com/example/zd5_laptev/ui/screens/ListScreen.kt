package com.example.zd5_laptev.ui.screens

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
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

//главный экран со списком
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    navController: NavHostController,
    specialties: List<Specialty>,
    isDark: Boolean,
    onToggleTheme: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Каталог ИТ-специальностей",
                        fontWeight = FontWeight.SemiBold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (isDark) "Тема: Тёмная" else "Тема: Светлая",
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium
                    )
                    Button(
                        onClick = onToggleTheme,
                        shape = RectangleShape
                    ) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = if (isDark) "Светлая тема" else "Тёмная тема")
                    }
                }
            }
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(specialties, key = { it.id }) { spec ->
                SpecialtyCard(
                    specialty = spec,
                    onClick = {
                        navController.navigate("detail/${spec.id}")
                    }
                )
            }
        }
    }
}

//карточка одной специальности
@Composable
fun SpecialtyCard(
    specialty: Specialty,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RectangleShape,
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = "Код: ${specialty.code}",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = specialty.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "${specialty.qualification} • ${specialty.duration}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

//предпросмотр светлой темы
@Preview(showBackground = true, name = "Список (Светлая тема)")
@Composable
fun ListScreenLightPreview() {
    val sample = listOf(
        Specialty(
            id = 1,
            title = "Информационные системы и программирование",
            description = "Разработка и тестирование программных модулей.",
            code = "09.02.07",
            duration = "3 года 10 месяцев",
            qualification = "Программист"
        )
    )
    MaterialTheme(colorScheme = LightColors, shapes = SharpShapes) {
        ListScreen(
            navController = rememberNavController(),
            specialties = sample,
            isDark = false,
            onToggleTheme = {}
        )
    }
}

//предпросмотр тёмной темы
@Preview(
    showBackground = true,
    name = "Список (Тёмная тема)",
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun ListScreenDarkPreview() {
    val sample = listOf(
        Specialty(
            id = 2,
            title = "Сетевое и системное администрирование",
            description = "Настройка и обслуживание сетей и серверов.",
            code = "09.02.06",
            duration = "3 года 10 месяцев",
            qualification = "Сетевой и системный администратор"
        )
    )
    MaterialTheme(colorScheme = DarkColors, shapes = SharpShapes) {
        ListScreen(
            navController = rememberNavController(),
            specialties = sample,
            isDark = true,
            onToggleTheme = {}
        )
    }
}
