package br.com.grupoaguiabranca.inovacao.data.repository

import br.com.grupoaguiabranca.inovacao.core.utils.InnovationScoreCalculator
import br.com.grupoaguiabranca.inovacao.domain.model.Badge
import br.com.grupoaguiabranca.inovacao.domain.model.BusinessDivision
import br.com.grupoaguiabranca.inovacao.domain.model.DashboardSummary
import br.com.grupoaguiabranca.inovacao.domain.model.Idea
import br.com.grupoaguiabranca.inovacao.domain.model.IdeaStatus
import br.com.grupoaguiabranca.inovacao.domain.model.Project
import br.com.grupoaguiabranca.inovacao.domain.model.ProjectStatus
import br.com.grupoaguiabranca.inovacao.domain.model.Strategy
import br.com.grupoaguiabranca.inovacao.domain.model.User
import br.com.grupoaguiabranca.inovacao.domain.model.UserRole

object DemoData {
    val users = listOf(
        User(
            id = "operator-demo",
            name = "Ana Souza",
            email = "operador@grupoaguiabranca.com.br",
            role = UserRole.Operator,
            division = BusinessDivision.Passenger,
            company = "Viação Águia Branca",
        ),
        User(
            id = "manager-demo",
            name = "Carlos Lima",
            email = "gestor@grupoaguiabranca.com.br",
            role = UserRole.Manager,
            division = BusinessDivision.Logistics,
            company = "VIX Logística",
        ),
        User(
            id = "leader-demo",
            name = "Marina Costa",
            email = "lider@grupoaguiabranca.com.br",
            role = UserRole.Leader,
            division = BusinessDivision.Holding,
            company = "Grupo Águia Branca",
        ),
    )

    val strategies = listOf(
        Strategy(
            id = "efficiency",
            title = "Eficiência operacional",
            description = "Reduzir desperdícios, retrabalho e tempo improdutivo nas operações.",
            division = null,
        ),
        Strategy(
            id = "customer-experience",
            title = "Experiência do cliente",
            description = "Elevar a qualidade da jornada de clientes, passageiros e parceiros.",
            division = null,
        ),
        Strategy(
            id = "sustainability",
            title = "Sustentabilidade",
            description = "Criar soluções com impacto positivo ambiental, social e econômico.",
            division = null,
        ),
        Strategy(
            id = "data-driven",
            title = "Gestão orientada por dados",
            description = "Usar dados para aumentar previsibilidade, governança e resultado.",
            division = BusinessDivision.Holding,
        ),
    )

    val ideas = listOf(
        buildIdea(
            id = "idea-1",
            title = "Checklist digital de pré-viagem",
            problem = "Parte das verificações operacionais ainda depende de papel e conferência manual.",
            expectedImpact = "Reduzir atrasos na saída dos veículos e aumentar rastreabilidade.",
            authorName = "Ana Souza",
            division = BusinessDivision.Passenger,
            strategyTitle = "Eficiência operacional",
            category = "Digitalização",
            impact = 5,
            urgency = 4,
            ease = 4,
            costReductionPotential = 72000.0,
            productivityGainPotential = 12,
            status = IdeaStatus.Prioritized,
        ),
        buildIdea(
            id = "idea-2",
            title = "Alerta de estoque crítico para peças",
            problem = "Peças de manutenção com baixo giro ficam paradas por muito tempo.",
            expectedImpact = "Reduzir capital empatado e apoiar decisões de desmobilização.",
            authorName = "Rafael Mendes",
            division = BusinessDivision.Logistics,
            strategyTitle = "Gestão orientada por dados",
            category = "Dados",
            impact = 5,
            urgency = 5,
            ease = 3,
            costReductionPotential = 130000.0,
            productivityGainPotential = 8,
            status = IdeaStatus.Approved,
        ),
        buildIdea(
            id = "idea-3",
            title = "Atendimento rápido via QR Code",
            problem = "Clientes aguardam para localizar canais corretos de suporte nas unidades.",
            expectedImpact = "Diminuir filas e melhorar experiência de atendimento.",
            authorName = "Bianca Alves",
            division = BusinessDivision.Commerce,
            strategyTitle = "Experiência do cliente",
            category = "Experiência",
            impact = 4,
            urgency = 3,
            ease = 5,
            costReductionPotential = 18000.0,
            productivityGainPotential = 6,
            status = IdeaStatus.Submitted,
        ),
    )

    val projects = listOf(
        Project(
            id = "project-1",
            title = "Piloto de checklist digital",
            sourceIdeaTitle = "Checklist digital de pré-viagem",
            division = BusinessDivision.Passenger,
            responsible = "Carlos Lima",
            status = ProjectStatus.Running,
            investment = 28000.0,
            expectedReturn = 92000.0,
            costReduction = 42000.0,
            productivityGain = 14,
            progress = 62,
        ),
        Project(
            id = "project-2",
            title = "Painel de estoque inteligente",
            sourceIdeaTitle = "Alerta de estoque crítico para peças",
            division = BusinessDivision.Logistics,
            responsible = "Marina Costa",
            status = ProjectStatus.Validation,
            investment = 50000.0,
            expectedReturn = 145000.0,
            costReduction = 88000.0,
            productivityGain = 9,
            progress = 78,
        ),
    )

    val badges = listOf(
        Badge("Primeira Ideia", "Registrou a primeira oportunidade no ecossistema.", true),
        Badge("Criador de Valor", "Teve uma ideia aprovada por um gestor.", true),
        Badge("Projeto Gerado", "Uma ideia virou iniciativa acompanhada.", true),
        Badge("Impacto Real", "Contribuiu para um projeto com resultado mensurável.", false),
    )

    val dashboardSummary = DashboardSummary(
        totalIdeas = ideas.size,
        approvedIdeas = ideas.count { it.status == IdeaStatus.Approved || it.status == IdeaStatus.ConvertedToProject },
        activeProjects = projects.count { it.status != ProjectStatus.Completed && it.status != ProjectStatus.Canceled },
        completedProjects = projects.count { it.status == ProjectStatus.Completed },
        totalInvestment = projects.sumOf { it.investment },
        expectedReturn = projects.sumOf { it.expectedReturn },
        costReduction = projects.sumOf { it.costReduction },
        averageProductivityGain = projects.map { it.productivityGain }.average().toInt(),
    )

    private fun buildIdea(
        id: String,
        title: String,
        problem: String,
        expectedImpact: String,
        authorName: String,
        division: BusinessDivision,
        strategyTitle: String,
        category: String,
        impact: Int,
        urgency: Int,
        ease: Int,
        costReductionPotential: Double,
        productivityGainPotential: Int,
        status: IdeaStatus,
    ) = Idea(
        id = id,
        title = title,
        problem = problem,
        expectedImpact = expectedImpact,
        authorName = authorName,
        division = division,
        strategyTitle = strategyTitle,
        category = category,
        impactScore = impact,
        urgencyScore = urgency,
        easeScore = ease,
        costReductionPotential = costReductionPotential,
        productivityGainPotential = productivityGainPotential,
        innovationScore = InnovationScoreCalculator.calculate(
            impact = impact,
            urgency = urgency,
            ease = ease,
            costReductionPotential = costReductionPotential,
            productivityGainPotential = productivityGainPotential,
        ),
        status = status,
    )
}
