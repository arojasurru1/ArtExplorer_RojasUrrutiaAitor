package com.example.artexplorer_rojasurrutiaaitor

import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.artexplorer_rojasurrutiaaitor.model.ImagenGaleria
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
        paddingValues -> Galeria()
    }

}
//TODO crear la variable para la accion del boton / manejador
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBarComponent(title : String){
    TopAppBar(title = {Text(title)}, actions = {Switch(checked = false, onCheckedChange = {blancoNegro = it})})
}

@Composable
fun Galeria(paddingValues: PaddingValues){
    LazyVerticalGrid(columns = GridCells.Adaptive(120.dp)) {
    }
}

@Composable
fun tarjetaGaleria(){
    Card(
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {

        AsyncImage(
            model = ImageRequest.Builder(context = LocalContext.current)
                .data(photo.imgSrc)
                .crossfade(true)
                .build(),
            error = painterResource(R.drawable.ic_broken_image),
            placeholder = painterResource(R.drawable.loading_img),
            contentDescription = stringResource(R.string.mars_photo),
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxWidth()
        )
    }
}