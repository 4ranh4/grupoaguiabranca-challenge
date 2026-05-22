package br.com.grupoaguiabranca.inovacao.ui.projects

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import br.com.grupoaguiabranca.inovacao.domain.model.Project
import br.com.grupoaguiabranca.inovacao.ui.components.EmptyStateCard
import br.com.grupoaguiabranca.inovacao.ui.components.ModernTopBar
import br.com.grupoaguiabranca.inovacao.ui.components.ProjectPreviewCard
import br.com.grupoaguiabranca.inovacao.ui.components.SecondaryButton
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBackground
import br.com.grupoaguiabranca.inovacao.ui.theme.GabWhite

@Composable
fun ProjectListScreen(
    projects: List<Project>,
    canEdit: Boolean,
    onCreateProject: () -> Unit,
    onAdvanceProject: (Project) -> Unit,
    onBack: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GabBackground),
    ) {
        ModernTopBar(title = "Projetos", subtitle = "portfólio de inovação", onBack = onBack)
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            if (canEdit) {
                SecondaryButton(text = "Novo projeto manual", onClick = onCreateProject, modifier = Modifier.fillMaxWidth())
            }
            if (projects.isEmpty()) {
                EmptyStateCard(
                    title = "Nenhum projeto criado",
                    description = "Projetos surgem quando ideias aprovadas são convertidas em iniciativas com investimento, prazo e retorno.",
                    actionLabel = if (canEdit) "Criar projeto" else "Voltar",
                    onAction = if (canEdit) onCreateProject else onBack,
                )
            } else {
                projects.forEach { project ->
                    ProjectPreviewCard(project)
                    if (canEdit) {
                        SecondaryButton(
                            text = if (project.progress >= 100) "Projeto concluído" else "Atualizar progresso",
                            onClick = { onAdvanceProject(project) },
                            modifier = Modifier.fillMaxWidth(),
                            enabled = project.progress < 100,
                        )
                    }
                }
            }
        }
    }
}
