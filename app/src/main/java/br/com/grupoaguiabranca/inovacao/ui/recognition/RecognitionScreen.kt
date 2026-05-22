package br.com.grupoaguiabranca.inovacao.ui.recognition

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.grupoaguiabranca.inovacao.ui.components.EmptyStateCard
import br.com.grupoaguiabranca.inovacao.ui.components.ModernTopBar
import br.com.grupoaguiabranca.inovacao.ui.components.Pill
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBackground
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlack
import br.com.grupoaguiabranca.inovacao.ui.theme.GabNavy
import br.com.grupoaguiabranca.inovacao.ui.theme.GabWhite

@Composable
fun RecognitionScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GabBackground),
    ) {
        ModernTopBar(title = "Trilha", subtitle = "engajamento e reconhecimento", onBack = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = GabNavy),
                elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("Programa ativo", style = MaterialTheme.typography.labelLarge, color = GabWhite.copy(alpha = 0.78f))
                    Text("Imova-se", style = MaterialTheme.typography.headlineMedium, color = GabWhite)
                    Text(
                        "Etapa de entrada para novas ideias, dores operacionais e oportunidades de melhoria.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = GabWhite.copy(alpha = 0.82f),
                    )
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.fillMaxWidth()) {
                listOf("Ideia", "Radar", "Projeto", "Impacto").forEach { step ->
                    Card(
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(containerColor = GabWhite),
                    ) {
                        Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Pill("", dark = true)
                            Text(step, style = MaterialTheme.typography.labelLarge, color = GabBlack)
                        }
                    }
                }
            }
            EmptyStateCard(
                title = "Reconhecimentos ainda bloqueados",
                description = "Badges serão liberados conforme ideias forem aprovadas, convertidas em projeto e gerarem impacto.",
                actionLabel = "Voltar",
                onAction = onBack,
            )
        }
    }
}
