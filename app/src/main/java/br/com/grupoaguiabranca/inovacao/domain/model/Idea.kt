package br.com.grupoaguiabranca.inovacao.domain.model

data class Idea(
    val id: String,
    val title: String,
    val problem: String,
    val expectedImpact: String,
    val authorName: String,
    val division: BusinessDivision,
    val strategyTitle: String,
    val category: String,
    val impactScore: Int,
    val urgencyScore: Int,
    val easeScore: Int,
    val costReductionPotential: Double,
    val productivityGainPotential: Int,
    val innovationScore: Int,
    val status: IdeaStatus,
)
