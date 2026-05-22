package br.com.grupoaguiabranca.inovacao.ui.strategy

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import br.com.grupoaguiabranca.inovacao.domain.model.Strategy
import br.com.grupoaguiabranca.inovacao.ui.components.EmptyStateCard
import br.com.grupoaguiabranca.inovacao.ui.components.ModernTopBar
import br.com.grupoaguiabranca.inovacao.ui.components.Pill
import br.com.grupoaguiabranca.inovacao.ui.components.PrimaryButton
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBackground
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlack
import br.com.grupoaguiabranca.inovacao.ui.theme.GabWhite

@Composable
fun StrategyListScreen(
    strategies: List<Strategy>,
    canManage: Boolean,
    onCreateStrategy: () -> Unit,
    onDeleteStrategy: (Strategy) -> Unit,
    onBack: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GabBackground),
    ) {
        ModernTopBar(title = "Estratégias", subtitle = "direcionamento corporativo", onBack = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            if (canManage) {
                PrimaryButton(text = "Nova orientação", onClick = onCreateStrategy, modifier = Modifier.fillMaxWidth())
            }
            if (strategies.isEmpty()) {
                EmptyStateCard(
                    title = "Nenhuma estratégia criada",
                    description = "A liderança pode cadastrar orientações para conectar ideias ao direcionamento do Grupo.",
                    actionLabel = if (canManage) "Criar orientação" else "Voltar",
                    onAction = if (canManage) onCreateStrategy else onBack,
                )
            } else {
                strategies.forEach { strategy ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = GabWhite),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Pill(strategy.division?.displayName ?: "Grupo Águia Branca")
                                if (canManage) {
                                    IconButton(onClick = { onDeleteStrategy(strategy) }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Excluir", tint = GabBlack)
                                    }
                                }
                            }
                            Text(strategy.title, style = MaterialTheme.typography.titleMedium, color = GabBlack, fontWeight = FontWeight.Black)
                            Text(strategy.description, style = MaterialTheme.typography.bodyMedium, color = GabBlack.copy(alpha = 0.68f))
                        }
                    }
                }
            }
        }
    }
}
