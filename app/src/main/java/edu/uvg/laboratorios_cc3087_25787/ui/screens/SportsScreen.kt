/*
Preguntas:
    1) Al quitar el weight o ancho del articulo este ya no se expande por lo que el espacio sobrente ya no se termina de ocupar
        y la columna ocupa solo el tamaño exigido por los textos, esto pasa porque el weight es lo que le da flexibilad al contenedor

    2) Porque pensando a futuro, el usar desde ahora modifier va a permitir que el componente se pueda reutilizar, ya que en el caso de utilizar
        por ejemplo un margen fijo sin modifier, al momento de que se aplique el mismo diseño en otra pantalla de diferente tamaño se cambiaría también el tamaño
        pensado para la pantalla original.
 */

package edu.uvg.laboratorios_cc3087_25787.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import edu.uvg.laboratorios_cc3087_25787.data.healthAndSportsArticles
import edu.uvg.laboratorios_cc3087_25787.ui.components.ArticleItem
import edu.uvg.laboratorios_cc3087_25787.ui.components.CategoryTabs
import edu.uvg.laboratorios_cc3087_25787.ui.components.CustomTopBar

@Composable
fun SportsScreen(modifier: Modifier = Modifier){
    Column(modifier = modifier.fillMaxSize().padding(horizontal = 16.dp)) {
        CustomTopBar(initialLogo = "S", appTitle = "Lecturas", actionText = "Escribir" ,modifier = Modifier.padding(top = 25.dp))

        Spacer(modifier = Modifier.height(16.dp))

        CategoryTabs(activeTab = "Para ti", inactiveTab1 = "Siguiendo", inactiveTab2 = "Destacados")

        Spacer(modifier = Modifier.height(24.dp))

        healthAndSportsArticles.forEach {
            article -> ArticleItem(article = article, modifier = Modifier.padding(bottom = 16.dp))
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SportsScreenPreview(){
    SportsScreen()
}