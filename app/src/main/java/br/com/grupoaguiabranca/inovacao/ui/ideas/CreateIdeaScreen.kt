package br.com.grupoaguiabranca.inovacao.ui.ideas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.grupoaguiabranca.inovacao.core.utils.InnovationScoreCalculator
import br.com.grupoaguiabranca.inovacao.domain.model.IdeaDraft
import br.com.grupoaguiabranca.inovacao.domain.model.Strategy
import br.com.grupoaguiabranca.inovacao.domain.model.User
import br.com.grupoaguiabranca.inovacao.ui.components.MetricCard
import br.com.grupoaguiabranca.inovacao.ui.components.ModernTopBar
import br.com.grupoaguiabranca.inovacao.ui.components.PrimaryButton
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBackground
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlack
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlue
import br.com.grupoaguiabranca.inovacao.ui.theme.GabNavy

@Composable
fun CreateIdeaScreen(
    user: User,
    strategies: List<Strategy>,
    onSubmit: (IdeaDraft) -> Unit,
    onBack: () -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var problem by remember { mutableStateOf("") }
    var expectedImpact by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("Operação") }
    var strategy by remember { mutableStateOf(strategies.firstOrNull()?.title ?: "A definir") }
    var costReduction by remember { mutableStateOf("0") }
    var productivityGain by remember { mutableStateOf("0") }
    var impact by remember { mutableFloatStateOf(3f) }
    var urgency by remember { mutableFloatStateOf(3f) }
    var ease by remember { mutableFloatStateOf(3f) }

    val costReductionValue = costReduction.toDoubleOrNull() ?: 0.0
    val productivityGainValue = productivityGain.toIntOrNull() ?: 0
    val score = InnovationScoreCalculator.calculate(
        impact = impact.toInt(),
        urgency = urgency.toInt(),
        ease = ease.toInt(),
        costReductionPotential = costReductionValue,
        productivityGainPotential = productivityGainValue,
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GabBackground),
    ) {
        ModernTopBar(title = "Nova ideia", subtitle = "captura operacional", onBack = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            MetricCard(
                label = "Radar de Valor",
                value = score.toString(),
                helper = "impacto, urgência, facilidade e resultado esperado",
                dark = true,
            )
            Field("Título da ideia", title) { title = it }
            Field("Dor ou problema observado", problem, minLines = 4) { problem = it }
            Field("Impacto esperado", expectedImpact, minLines = 3) { expectedImpact = it }
            Field("Categoria", category) { category = it }
            Field("Estratégia vinculada", strategy) { strategy = it }
            Field("Potencial de redução de custos em R$", costReduction) { costReduction = it.filter(Char::isDigit) }
            Field("Ganho de produtividade estimado em %", productivityGain) { productivityGain = it.filter(Char::isDigit) }
            ScoreSlider("Impacto estratégico", impact) { impact = it }
            ScoreSlider("Urgência", urgency) { urgency = it }
            ScoreSlider("Facilidade", ease) { ease = it }
            PrimaryButton(
                text = "Enviar para análise",
                onClick = {
                    onSubmit(
                        IdeaDraft(
                            title = title,
                            problem = problem,
                            expectedImpact = expectedImpact,
                            category = category,
                            strategyTitle = strategy,
                            division = user.division,
                            impactScore = impact.toInt(),
                            urgencyScore = urgency.toInt(),
                            easeScore = ease.toInt(),
                            costReductionPotential = costReductionValue,
                            productivityGainPotential = productivityGainValue,
                        ),
                    )
                },
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}

@Composable
private fun Field(
    label: String,
    value: String,
    minLines: Int = 1,
    onChange: (String) -> Unit,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(label) },
        minLines = minLines,
        shape = RoundedCornerShape(18.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = GabBackground,
            unfocusedContainerColor = GabBackground,
            focusedBorderColor = GabBlue,
            unfocusedBorderColor = GabNavy.copy(alpha = 0.28f),
            focusedLabelColor = GabNavy,
            unfocusedLabelColor = GabBlack,
            cursorColor = GabBlue,
        ),
    )
}

@Composable
private fun ScoreSlider(label: String, value: Float, onValueChange: (Float) -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text("$label: ${value.toInt()}", style = MaterialTheme.typography.labelLarge, color = GabBlack)
        Slider(value = value, onValueChange = onValueChange, valueRange = 1f..5f, steps = 3)
    }
}
