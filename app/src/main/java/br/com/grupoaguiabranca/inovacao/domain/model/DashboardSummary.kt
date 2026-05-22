package br.com.grupoaguiabranca.inovacao.domain.model

data class DashboardSummary(
    val totalIdeas: Int,
    val approvedIdeas: Int,
    val activeProjects: Int,
    val completedProjects: Int,
    val totalInvestment: Double,
    val expectedReturn: Double,
    val costReduction: Double,
    val averageProductivityGain: Int,
)
