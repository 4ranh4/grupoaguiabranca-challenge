package br.com.grupoaguiabranca.inovacao.domain.model

import br.com.grupoaguiabranca.inovacao.core.utils.InnovationScoreCalculator

object AppFactories {
    fun ideaFromDraft(
        draft: IdeaDraft,
        authorName: String,
        id: String,
    ): Idea {
        return Idea(
            id = id,
            title = draft.title.ifBlank { "Ideia sem título" },
            problem = draft.problem.ifBlank { "Problema não informado." },
            expectedImpact = draft.expectedImpact.ifBlank { "Impacto a validar com o gestor." },
            authorName = authorName,
            division = draft.division,
            strategyTitle = draft.strategyTitle,
            category = draft.category.ifBlank { "Operação" },
            impactScore = draft.impactScore,
            urgencyScore = draft.urgencyScore,
            easeScore = draft.easeScore,
            costReductionPotential = draft.costReductionPotential,
            productivityGainPotential = draft.productivityGainPotential,
            innovationScore = InnovationScoreCalculator.calculate(
                impact = draft.impactScore,
                urgency = draft.urgencyScore,
                ease = draft.easeScore,
                costReductionPotential = draft.costReductionPotential,
                productivityGainPotential = draft.productivityGainPotential,
            ),
            status = IdeaStatus.Submitted,
        )
    }

    fun projectFromIdea(
        idea: Idea,
        managerName: String,
        id: String,
    ): Project {
        val investment = (idea.costReductionPotential * 0.28).coerceAtLeast(8_000.0)
        val expectedReturn = idea.costReductionPotential + (idea.productivityGainPotential * 3_500.0)

        return Project(
            id = id,
            title = "Projeto: ${idea.title}",
            sourceIdeaTitle = idea.title,
            division = idea.division,
            responsible = managerName,
            status = ProjectStatus.Planning,
            investment = investment,
            expectedReturn = expectedReturn,
            costReduction = idea.costReductionPotential,
            productivityGain = idea.productivityGainPotential,
            progress = 10,
        )
    }
}
