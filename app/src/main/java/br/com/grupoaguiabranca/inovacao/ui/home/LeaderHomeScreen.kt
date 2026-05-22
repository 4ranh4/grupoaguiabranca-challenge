package br.com.grupoaguiabranca.inovacao.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import br.com.grupoaguiabranca.inovacao.core.utils.RoiCalculator
import br.com.grupoaguiabranca.inovacao.domain.model.Idea
import br.com.grupoaguiabranca.inovacao.domain.model.Project
import br.com.grupoaguiabranca.inovacao.domain.model.User
import br.com.grupoaguiabranca.inovacao.ui.components.ActionTile
import br.com.grupoaguiabranca.inovacao.ui.components.DashboardHero
import br.com.grupoaguiabranca.inovacao.ui.components.EmptyStateCard
import br.com.grupoaguiabranca.inovacao.ui.components.MetricCard
import br.com.grupoaguiabranca.inovacao.ui.components.ModernBottomBar
import br.com.grupoaguiabranca.inovacao.ui.components.ProjectPreviewCard
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBackground
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlack
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlue
import br.com.grupoaguiabranca.inovacao.ui.theme.GabNavy
import java.text.NumberFormat
import java.util.Locale

@Composable
fun LeaderHomeScreen(
    user: User,
    ideas: List<Idea>,
    projects: List<Project>,
    onManageStrategies: () -> Unit,
    onOpenProjects: () -> Unit,
    onOpenDashboard: () -> Unit,
    onOpenRecognition: () -> Unit,
    onLogout: () -> Unit,
) {
    val currency = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
    val investment = projects.sumOf { it.investment }
    val expectedReturn = projects.sumOf { it.expectedReturn }
    val costReduction = projects.sumOf { it.costReduction }
    val productivity = projects.map { it.productivityGain }.average().takeIf { !it.isNaN() }?.toInt() ?: 0
    val roi = RoiCalculator.calculate(investment, expectedReturn).toInt()

    Scaffold(
        containerColor = GabBackground,
        bottomBar = {
            ModernBottomBar(
                role = user.role,
                selected = "home",
                onHome = {},
                onIdea = onOpenDashboard,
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
                primaryValue = "$roi%",
                primaryLabel = "ROI previsto",
                activeProjects = projects.count { it.progress < 100 },
                onLogout = onLogout,
            )
            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard("Retorno", currency.format(expectedReturn), "valor estimado", Modifier.weight(1f))
                    MetricCard("Economia", currency.format(costReduction), "custos evitados", Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    MetricCard("Produtividade", "+$productivity%", "ganho médio", Modifier.weight(1f))
                    MetricCard("Ideias", ideas.size.toString(), "no funil", Modifier.weight(1f))
                }
                Card(
                    shape = RoundedCornerShape(28.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text("Curva de valor", style = MaterialTheme.typography.titleLarge, color = GabBlack)
                        MiniChart(hasData = projects.isNotEmpty())
                    }
                }
                Text("Portfólio", style = MaterialTheme.typography.titleLarge, color = GabBlack)
                if (projects.isEmpty()) {
                    EmptyStateCard(
                        title = "Nenhum projeto ativo",
                        description = "Projetos criados por gestores aparecerão aqui com ROI, progresso e impacto consolidado.",
                        actionLabel = "Criar estratégia",
                        onAction = onManageStrategies,
                    )
                } else {
                    projects.take(3).forEach { ProjectPreviewCard(it) }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    ActionTile(Icons.Default.Lightbulb, "Estratégias", onManageStrategies, Modifier.weight(1f))
                    ActionTile(Icons.Default.Work, "Projetos", onOpenProjects, Modifier.weight(1f))
                    ActionTile(Icons.Default.EmojiEvents, "Trilha", onOpenRecognition, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun MiniChart(hasData: Boolean) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        val values = if (hasData) listOf(28, 46, 38, 70, 58, 84) else listOf(18, 18, 18, 18, 18, 18)
        values.forEachIndexed { index, value ->
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.Bottom) {
                androidx.compose.foundation.layout.Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(value.dp)
                        .clip(RoundedCornerShape(topStart = 999.dp, topEnd = 999.dp, bottomStart = 8.dp, bottomEnd = 8.dp))
                        .background(if (index % 2 == 0) GabNavy else GabBlue),
                )
            }
        }
    }
}
