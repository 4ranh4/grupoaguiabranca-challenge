package br.com.grupoaguiabranca.inovacao.core.session

import br.com.grupoaguiabranca.inovacao.domain.model.User

data class UserSession(
    val user: User,
    val isAuthenticated: Boolean = true,
)
