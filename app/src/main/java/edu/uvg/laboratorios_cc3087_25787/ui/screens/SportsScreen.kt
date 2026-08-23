package com.example.laboratorios_cc3087.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.uvg.laboratorios_cc3087_25787.data.healthAndSportsArticles
import edu.uvg.laboratorios_cc3087_25787.ui.components.CategoryTabs
import edu.uvg.laboratorios_cc3087_25787.ui.components.CustomTopBar
import edu.uvg.laboratorios_cc3087_25787.data.healthAndSportsArticles
import edu.uvg.laboratorios_cc3087_25787.model.Article
import edu.uvg.laboratorios_cc3087_25787.ui.components.ArticleItem

@Composable
fun DeportesScreen(
    modifier: Modifier = Modifier
) {
    var selectedTab by rememberSaveable { mutableStateOf("Para ti") }
    var searchQuery by rememberSaveable { mutableStateOf("") }
    var showShortReadsOnly by rememberSaveable { mutableStateOf(false) }
    var applauseCount by rememberSaveable { mutableStateOf(0) }

    val derivedArticles = healthAndSportsArticles.filter { articulo ->
        val matchesSearch = articulo.title.contains(searchQuery, ignoreCase = true) ||
                articulo.author.contains(searchQuery, ignoreCase = true)

        val matchesShortReads = if (showShortReadsOnly) articulo.readingMinutes <= 5 else true

        val matchesTab = when (selectedTab) {
            "Para ti" -> true
            "Siguiendo" -> articulo.isAuthorFollowed
            "Destacados" -> articulo.isFeatured
            else -> true
        }

        matchesSearch && matchesShortReads && matchesTab
    }

    val resultCount = derivedArticles.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        CustomTopBar(
            initialLogo = "S",
            appTitle = "Salud y Deporte",
            actionText = "Escribir",
            modifier = Modifier.padding(top = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        CategoryTabs(
            selectedTab = selectedTab,
            onTabSelected = { newTab -> selectedTab = newTab }
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            label = { Text("Buscar por título o autor") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Switch(
                checked = showShortReadsOnly,
                onCheckedChange = { showShortReadsOnly = it }
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Solo lecturas cortas")

            Spacer(modifier = Modifier.weight(1f))

            Text(text = "$resultCount resultados", color = Color.Gray)
        }
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterEnd
        ) {
            TextButton(
                onClick = { applauseCount++ },
                modifier = Modifier.border(1.dp, Color.Gray, RoundedCornerShape(16.dp))
            ) {
                Text(text = "Aplaudir - $applauseCount", color = Color.Black)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (derivedArticles.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No se encontraron artículos\nCambia la pestaña, la búsqueda o el filtro.",
                    textAlign = TextAlign.Center,
                    color = Color.Gray
                )
            }
        } else {
            derivedArticles.forEach { article ->
                ArticleItem(
                    article = article,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
        }
    }
}

@Composable
fun DeportesContent(
    visibleArticles: List<Article>,
    searchQuery: String,
    onSearchQueryChange: (String) -> Unit,
    showShortReadsOnly: Boolean,
    onShortReadsOnlyChange: (Boolean) -> Unit,
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    applauseCount: Int,
    onApplaud: () -> Unit,
    modifier: Modifier = Modifier
) {
    val resultCount = visibleArticles.size

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
    ) {
        CustomTopBar(
            initialLogo = "S",
            appTitle = "Salud y Deporte",
            actionText = "Escribir",
            modifier = Modifier.padding(top = 16.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        CategoryTabs(
            selectedTab = selectedTab,
            onTabSelected = onTabSelected
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = onSearchQueryChange,
            label = { Text("Buscar por título o autor") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Switch(
                checked = showShortReadsOnly,
                onCheckedChange = onShortReadsOnlyChange
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Solo lecturas cortas")

            Spacer(modifier = Modifier.weight(1f))

            Text(text = "$resultCount resultados", color = Color.Gray)
        }

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.CenterEnd
        ) {
            TextButton(
                onClick = onApplaud,
                modifier = Modifier.border(1.dp, Color.Gray, RoundedCornerShape(16.dp))
            ) {
                Text(text = "Aplaudir - $applauseCount", color = Color.Black)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (visibleArticles.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No se encontraron artículos\nCambia la pestaña, la búsqueda o el filtro.",
                    textAlign = TextAlign.Center,
                    color = Color.Gray
                )
            }
        } else {
            visibleArticles.forEach { article ->
                ArticleItem(
                    article = article,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DeportesScreenPreview() {
    DeportesScreen()
}