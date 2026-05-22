package br.com.grupoaguiabranca.inovacao.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = GabNavy,
    onPrimary = GabWhite,
    secondary = GabBlue,
    onSecondary = GabWhite,
    background = GabBackground,
    onBackground = GabBlack,
    surface = GabWhite,
    onSurface = GabBlack,
    surfaceVariant = GabBackground,
    onSurfaceVariant = GabBlack,
    outline = GabNavy,
)

@Composable
fun GrupoAguiaBrancaTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = AppTypography,
        content = content,
    )
}
