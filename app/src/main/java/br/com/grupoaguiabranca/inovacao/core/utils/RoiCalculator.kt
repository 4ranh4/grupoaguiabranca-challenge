package br.com.grupoaguiabranca.inovacao.core.utils

object RoiCalculator {
    fun calculate(investment: Double, expectedReturn: Double): Double {
        if (investment <= 0.0) return 0.0
        return ((expectedReturn - investment) / investment) * 100
    }
}
