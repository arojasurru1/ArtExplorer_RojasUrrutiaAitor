package com.example.artexplorer_rojasurrutiaaitor

import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artexplorer_rojasurrutiaaitor.ui.theme.ArtExplorer_RojasUrrutiaAitorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtExplorer_RojasUrrutiaAitorTheme {
                PantallaPrincipal()
            }
        }
    }
}
@Composable
fun PantallaPrincipal(){
    Scaffold(modifier = Modifier.fillMaxSize(), topBar = {TopBarComponent(title = "Art Explorer")}) {
        paddingValues -> Galeria( paddingValues = paddingValues)
    }

}
//TODO crear la variable para la accion del boton / manejador
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarComponent(title : String){
    TopAppBar(title = {Text(title)}, actions = {Switch(checked = false, onCheckedChange = {/*blancoNegro = it*/})})
}

@Composable
fun Galeria(paddingValues: PaddingValues , items: List<Juego>){
    LazyVerticalGrid(columns = GridCells.Adaptive(120.dp), modifier = Modifier.padding(paddingValues)) {
        Items()
    }
}

@Composable
fun tarjetaGaleria(){
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        CardGaleria("https://android.com/sample_image.jpg","Marte")
    }
}


@Composable
fun CardGaleria(imageUrl: String,titulo: String){
    var isSelected by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(targetValue = if (isSelected) 1.05f else 1f)
    Column(
        modifier = Modifier
            .padding(8.dp)
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .clickable { isSelected = !isSelected }
    ) {
        AsyncImage(
            model = imageUrl,
            contentDescription = titulo,
            modifier = Modifier.clip(RoundedCornerShape(12.dp))
        )
    }

}