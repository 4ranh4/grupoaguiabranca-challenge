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
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.filled.EmojiEvents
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
fun ManagerHomeScreen(
    user: User,
    ideas: List<Idea>,
    projects: List<Project>,
    onOpenStrategies: () -> Unit,
    onReviewIdeas: () -> Unit,
    onOpenProjects: () -> Unit,
    onOpenRecognition: () -> Unit,
    onLogout: () -> Unit,
) {
    val queue = ideas.filter { it.status != IdeaStatus.ConvertedToProject && it.status != IdeaStatus.Rejected }
    val topScore = ideas.maxOfOrNull { it.innovationScore } ?: 0

    Scaffold(
        containerColor = GabBackground,
        bottomBar = {
            ModernBottomBar(
                role = user.role,
                selected = "home",
                onHome = {},
                onIdea = onReviewIdeas,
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
                primaryValue = queue.size.toString(),
                primaryLabel = "ideias na fila",
                activeProjects = projects.count { it.progress < 100 },
                onLogout = onLogout,
            )
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard("Top Radar", topScore.toString(), "maior potencial", Modifier.weight(1f))
                    MetricCard("Aprovadas", ideas.count { it.status == IdeaStatus.Approved }.toString(), "prontas", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard("Projetos", projects.size.toString(), "criados", Modifier.weight(1f))
                    MetricCard("Divisão", user.division.displayName, "gestão", Modifier.weight(1f))
                }
                Text("Prioridade agora", style = MaterialTheme.typography.titleLarge, color = GabBlack)
                if (queue.isEmpty()) {
                    EmptyStateCard(
                        title = "Nenhuma ideia na fila",
                        description = "Quando operadores enviarem ideias, elas aparecerão aqui para priorização e aprovação.",
                        actionLabel = "Ver estratégias",
                        onAction = onOpenStrategies,
                    )
                } else {
                    queue.sortedByDescending { it.innovationScore }.take(3).forEach { IdeaPreviewCard(it) }
                }
                Text("Ações", style = MaterialTheme.typography.titleLarge, color = GabBlack)
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ActionTile(Icons.Default.Lightbulb, "Revisar", onReviewIdeas, Modifier.weight(1f))
                    ActionTile(Icons.Default.Work, "Projetos", onOpenProjects, Modifier.weight(1f))
                    ActionTile(Icons.Default.EmojiEvents, "Trilha", onOpenRecognition, Modifier.weight(1f))
                }
            }
        }
    }
}
