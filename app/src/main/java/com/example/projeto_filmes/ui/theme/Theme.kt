package com.example.projeto_filmes.ui.theme


import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable


// Tema claro (branco com vermelho)
private val LightColors = lightColorScheme(
    primary = Vermelho,
    onPrimary = Branco,
    secondary = Preto,
    onSecondary = Branco,
    background = Branco,
    onBackground = Preto,
    surface = Branco,
    onSurface = Preto,
    error = VermelhoEscuro,
    onError = Branco
)

// Tema escuro (preto com vermelho)
private val DarkColors = darkColorScheme(
    primary = Vermelho,
    onPrimary = Branco,
    secondary = VermelhoEscuro,
    onSecondary = Branco,
    background = Preto,
    onBackground = Branco,
    surface = CinzaFundo,
    onSurface = Branco,
    error = VermelhoEscuro,
    onError = Branco
)

// Encapsula o tema do app
@Composable
fun FilmesAppTheme(
    darkTheme: Boolean = true,     // escuro por padrão
    dynamicColor: Boolean = false, // mantemos a paleta fixa do app
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) DarkColors else LightColors
    MaterialTheme(
        colorScheme = colors,
        typography = MaterialTheme.typography,
        content = content
    )
}