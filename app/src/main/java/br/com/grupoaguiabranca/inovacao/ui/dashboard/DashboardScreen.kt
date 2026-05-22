package br.com.grupoaguiabranca.inovacao.ui.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.grupoaguiabranca.inovacao.core.utils.RoiCalculator
import br.com.grupoaguiabranca.inovacao.domain.model.DashboardSummary
import br.com.grupoaguiabranca.inovacao.ui.components.MetricCard
import br.com.grupoaguiabranca.inovacao.ui.components.ModernTopBar
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBackground
import java.text.NumberFormat
import java.util.Locale

@Composable
fun DashboardScreen(
    summary: DashboardSummary,
    onBack: () -> Unit,
) {
    val currency = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
    val roi = RoiCalculator.calculate(summary.totalInvestment, summary.expectedReturn).toInt()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GabBackground),
    ) {
        ModernTopBar(title = "Dashboard", subtitle = "resultados consolidados", onBack = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard("ROI", "$roi%", "retorno previsto", Modifier.weight(1f), dark = true)
                MetricCard("Projetos", summary.activeProjects.toString(), "ativos", Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard("Ideias", summary.totalIdeas.toString(), "no funil", Modifier.weight(1f))
                MetricCard("Aprovadas", summary.approvedIdeas.toString(), "validadas", Modifier.weight(1f))
            }
            MetricCard("Retorno estimado", currency.format(summary.expectedReturn), "soma do portfólio")
            MetricCard("Redução de custos", currency.format(summary.costReduction), "economia prevista")
            MetricCard("Produtividade", "+${summary.averageProductivityGain}%", "ganho médio")
        }
    }
}
