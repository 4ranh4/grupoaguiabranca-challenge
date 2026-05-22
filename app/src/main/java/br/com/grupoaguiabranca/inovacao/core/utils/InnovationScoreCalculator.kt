package br.com.grupoaguiabranca.inovacao.core.utils

object InnovationScoreCalculator {
    fun calculate(
        impact: Int,
        urgency: Int,
        ease: Int,
        costReductionPotential: Double,
        productivityGainPotential: Int,
    ): Int {
        val financialWeight = when {
            costReductionPotential >= 100_000.0 -> 5
            costReductionPotential >= 50_000.0 -> 4
            costReductionPotential >= 10_000.0 -> 3
            costReductionPotential > 0.0 -> 2
            else -> 1
        }

        val productivityWeight = when {
            productivityGainPotential >= 20 -> 5
            productivityGainPotential >= 10 -> 4
            productivityGainPotential >= 5 -> 3
            productivityGainPotential > 0 -> 2
            else -> 1
        }

        return impact + urgency + ease + financialWeight + productivityWeight
    }
}
