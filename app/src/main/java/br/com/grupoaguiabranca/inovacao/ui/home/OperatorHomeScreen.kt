package br.com.grupoaguiabranca.inovacao.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.grupoaguiabranca.inovacao.domain.model.Idea
import br.com.grupoaguiabranca.inovacao.domain.model.IdeaStatus
import br.com.grupoaguiabranca.inovacao.domain.model.Project
import br.com.grupoaguiabranca.inovacao.domain.model.User
import br.com.grupoaguiabranca.inovacao.ui.components.ActionTile
import br.com.grupoaguiabranca.inovacao.ui.components.DashboardHero
import br.com.grupoaguiabranca.inovacao.ui.components.EmptyStateCard
import br.com.grupoaguiabranca.inovacao.ui.components.IdeaPreviewCard
import br.com.grupoaguiabranca.inovacao.ui.components.MetricCard
import br.com.grupoaguiabranca.inovacao.ui.components.ModernBottomBar
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBackground
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlack

@Composable
fun OperatorHomeScreen(
    user: User,
    ideas: List<Idea>,
    projects: List<Project>,
    onOpenStrategies: () -> Unit,
    onCreateIdea: () -> Unit,
    onOpenProjects: () -> Unit,
    onOpenRecognition: () -> Unit,
    onLogout: () -> Unit,
) {
    val myIdeas = ideas.filter { it.authorName == user.name }
    val averageScore = myIdeas.takeIf { it.isNotEmpty() }?.map { it.innovationScore }?.average()?.toInt() ?: 0

    Scaffold(
        containerColor = GabBackground,
        bottomBar = {
            ModernBottomBar(
                role = user.role,
                selected = "home",
                onHome = {},
                onIdea = onCreateIdea,
                onProjects = onOpenProjects,
                onRecognition = onOpenRecognition,
            )
        },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(GabBackground)
                .padding(padding)
                .verticalScroll(rememberScrollState()),
        ) {
            DashboardHero(
                user = user,
                primaryValue = myIdeas.size.toString(),
                primaryLabel = "ideias enviadas por você",
                activeProjects = projects.count { it.progress < 100 },
                onLogout = onLogout,
            )
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard("Em análise", myIdeas.count { it.status == IdeaStatus.Submitted || it.status == IdeaStatus.Prioritized }.toString(), "aguardando gestor", Modifier.weight(1f))
                    MetricCard("Aprovadas", myIdeas.count { it.status == IdeaStatus.Approved || it.status == IdeaStatus.ConvertedToProject }.toString(), "validadas", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard("Radar médio", averageScore.toString(), "potencial", Modifier.weight(1f))
                    MetricCard("Divisão", user.division.displayName, "origem", Modifier.weight(1f))
                }
                Text("Ações rápidas", style = MaterialTheme.typography.titleLarge, color = GabBlack)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ActionTile(Icons.Default.AddCircle, "Nova ideia", onCreateIdea, Modifier.weight(1f))
                    ActionTile(Icons.Default.Lightbulb, "Estratégias", onOpenStrategies, Modifier.weight(1f))
                    ActionTile(Icons.Default.EmojiEvents, "Badges", onOpenRecognition, Modifier.weight(1f))
                }
                Text("Minhas ideias", style = MaterialTheme.typography.titleLarge, color = GabBlack)
                if (myIdeas.isEmpty()) {
                    EmptyStateCard(
                        title = "Registre sua primeira ideia",
                        description = "Capture uma dor real da operação e acompanhe o avanço pelo Radar de Valor.",
                        actionLabel = "Cadastrar ideia",
                        onAction = onCreateIdea,
                    )
                } else {
                    myIdeas.forEach { IdeaPreviewCard(it) }
                }
            }
        }
    }
}
