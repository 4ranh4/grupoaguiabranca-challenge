package br.com.grupoaguiabranca.inovacao.ui.ideas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.grupoaguiabranca.inovacao.domain.model.Idea
import br.com.grupoaguiabranca.inovacao.domain.model.IdeaStatus
import br.com.grupoaguiabranca.inovacao.ui.components.EmptyStateCard
import br.com.grupoaguiabranca.inovacao.ui.components.IdeaPreviewCard
import br.com.grupoaguiabranca.inovacao.ui.components.MetricCard
import br.com.grupoaguiabranca.inovacao.ui.components.ModernTopBar
import br.com.grupoaguiabranca.inovacao.ui.components.PrimaryButton
import br.com.grupoaguiabranca.inovacao.ui.components.SecondaryButton
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBackground

@Composable
fun IdeaReviewScreen(
    ideas: List<Idea>,
    onApprove: (Idea) -> Unit,
    onReject: (Idea) -> Unit,
    onConvertToProject: (Idea) -> Unit,
    onBack: () -> Unit,
) {
    val sorted = ideas.sortedByDescending { it.innovationScore }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GabBackground),
    ) {
        ModernTopBar(title = "Banco de ideias", subtitle = "priorização por valor", onBack = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard("Fila", sorted.size.toString(), "para decisão", Modifier.weight(1f))
                MetricCard("Top Radar", (sorted.maxOfOrNull { it.innovationScore } ?: 0).toString(), "maior potencial", Modifier.weight(1f))
            }
            if (sorted.isEmpty()) {
                EmptyStateCard(
                    title = "Banco de ideias vazio",
                    description = "As ideias enviadas pelos operadores aparecerão aqui para curadoria e priorização.",
                    actionLabel = "Voltar",
                    onAction = onBack,
                )
            } else {
                sorted.forEach { idea ->
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        IdeaPreviewCard(idea)
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            SecondaryButton(
                                text = "Reprovar",
                                onClick = { onReject(idea) },
                                modifier = Modifier.weight(1f),
                                enabled = idea.status != IdeaStatus.ConvertedToProject,
                            )
                            PrimaryButton(
                                text = if (idea.status == IdeaStatus.Approved) "Gerar projeto" else "Aprovar",
                                onClick = {
                                    if (idea.status == IdeaStatus.Approved) onConvertToProject(idea) else onApprove(idea)
                                },
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }
        }
    }
}
