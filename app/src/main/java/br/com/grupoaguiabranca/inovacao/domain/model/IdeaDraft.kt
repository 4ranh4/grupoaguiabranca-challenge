package br.com.grupoaguiabranca.inovacao.domain.model

data class IdeaDraft(
    val title: String,
    val problem: String,
    val expectedImpact: String,
    val category: String,
    val strategyTitle: String,
    val division: BusinessDivision,
    val impactScore: Int,
    val urgencyScore: Int,
    val easeScore: Int,
    val costReductionPotential: Double,
    val productivityGainPotential: Int,
)
