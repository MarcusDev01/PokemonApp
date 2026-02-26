package br.com.MarcusDev01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.MarcusDev01.ui.theme.PokemonStarterTheme
import org.w3c.dom.Text


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokemonStarterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                PokemonStarterScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun PokemonStarterScreen(modifier: Modifier = Modifier) {

    var pokemonSelected by remember { mutableStateOf(starters.first()) }
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        PokeHeader("Escolha seu pokémon inicial")
        Spacer(modifier = Modifier.height(100.dp))
        PokeCard(pokemonSelected)
        Spacer(modifier = Modifier.height(100.dp))
        PokemonOptionsList(starters, pokemonSelected) {
            pokemonSelected = it
        }
    }
}

@Composable
fun PokeHeader(
    label: String
) {
    Text(
        label,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center,
        modifier = Modifier.fillMaxWidth()
    )
}

data class Pokemon(
    val name: String,
    val imageRes: Int = R.drawable.pokeball_unselected
)

val starters = listOf(
    Pokemon("Bulbassaur", R.drawable.bulbassaur),
    Pokemon("Charmander", R.drawable.charmander),
    Pokemon("Squirtle", R.drawable.squirtle)
)

@Composable
fun PokeCard(pokemon: Pokemon) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(pokemon.imageRes),
            contentDescription = "Imagem do Pokémon ${pokemon.name}",
            modifier = Modifier.size(250.dp)
        )

        Text(
            pokemon.name.uppercase(),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun PokemonOption(
    pokemon: Pokemon,
    selected: Boolean,
    onSelected: (Pokemon) -> Unit
) {
    Column(
        modifier = Modifier
            .padding(8.dp)
            .clickable { onSelected(pokemon) },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = if (selected)
                painterResource(R.drawable.pokeball_selected)
            else painterResource(R.drawable.pokeball_unselected),
            contentDescription = "",
            modifier = Modifier.size(40.dp),
            colorFilter = if (isSystemInDarkTheme() && !selected)
                ColorFilter.tint(Color.White)
            else null


        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(pokemon.name, fontSize = 18.sp)
    }
}


@Composable
fun PokemonOptionsList(
    pokemons: List<Pokemon>,
    pokemonSelected: Pokemon,
    onSelected: (Pokemon) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        pokemons.forEach {//pokemon->(para substituir o it)
            PokemonOption(it, it == pokemonSelected) {
                onSelected(it)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PokemonStarterScreenPreview() {
    PokemonStarterTheme {
        PokemonStarterScreen()
    }
}