package br.com.grupoaguiabranca.inovacao

import androidx.compose.runtime.Composable
import br.com.grupoaguiabranca.inovacao.ui.navigation.AppNavHost
import br.com.grupoaguiabranca.inovacao.ui.theme.GrupoAguiaBrancaTheme

@Composable
fun GrupoAguiaBrancaApp() {
    GrupoAguiaBrancaTheme {
        AppNavHost()
    }
}
