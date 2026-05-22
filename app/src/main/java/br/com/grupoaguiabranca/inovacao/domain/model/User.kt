package br.com.grupoaguiabranca.inovacao.domain.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val role: UserRole,
    val division: BusinessDivision,
    val company: String,
)
