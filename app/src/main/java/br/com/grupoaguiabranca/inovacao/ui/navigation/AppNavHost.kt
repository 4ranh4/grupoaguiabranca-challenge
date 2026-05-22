package br.com.grupoaguiabranca.inovacao.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import br.com.grupoaguiabranca.inovacao.data.repository.DemoData
import br.com.grupoaguiabranca.inovacao.domain.model.AppFactories
import br.com.grupoaguiabranca.inovacao.domain.model.BusinessDivision
import br.com.grupoaguiabranca.inovacao.domain.model.DashboardSummary
import br.com.grupoaguiabranca.inovacao.domain.model.Idea
import br.com.grupoaguiabranca.inovacao.domain.model.IdeaStatus
import br.com.grupoaguiabranca.inovacao.domain.model.Project
import br.com.grupoaguiabranca.inovacao.domain.model.ProjectStatus
import br.com.grupoaguiabranca.inovacao.domain.model.Strategy
import br.com.grupoaguiabranca.inovacao.domain.model.User
import br.com.grupoaguiabranca.inovacao.domain.model.UserRole
import br.com.grupoaguiabranca.inovacao.ui.auth.LoginScreen
import br.com.grupoaguiabranca.inovacao.ui.dashboard.DashboardScreen
import br.com.grupoaguiabranca.inovacao.ui.home.LeaderHomeScreen
import br.com.grupoaguiabranca.inovacao.ui.home.ManagerHomeScreen
import br.com.grupoaguiabranca.inovacao.ui.home.OperatorHomeScreen
import br.com.grupoaguiabranca.inovacao.ui.ideas.CreateIdeaScreen
import br.com.grupoaguiabranca.inovacao.ui.ideas.IdeaReviewScreen
import br.com.grupoaguiabranca.inovacao.ui.projects.ProjectListScreen
import br.com.grupoaguiabranca.inovacao.ui.recognition.RecognitionScreen
import br.com.grupoaguiabranca.inovacao.ui.strategy.StrategyListScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    var currentUser by remember { mutableStateOf<User?>(null) }
    val strategies = remember { mutableStateListOf<Strategy>() }
    val ideas = remember { mutableStateListOf<Idea>() }
    val projects = remember { mutableStateListOf<Project>() }

    fun navigateHome(user: User) {
        val route = when (user.role) {
            UserRole.Operator -> Routes.OPERATOR_HOME
            UserRole.Manager -> Routes.MANAGER_HOME
            UserRole.Leader -> Routes.LEADER_HOME
        }
        navController.navigate(route) {
            popUpTo(Routes.LOGIN) { inclusive = true }
        }
    }

    fun logout() {
        currentUser = null
        navController.navigate(Routes.LOGIN) {
            popUpTo(0)
        }
    }

    NavHost(navController = navController, startDestination = Routes.LOGIN) {
        composable(Routes.LOGIN) {
            LoginScreen(users = DemoData.users, onLogin = { user ->
                currentUser = user
                navigateHome(user)
            })
        }

        composable(Routes.OPERATOR_HOME) {
            OperatorHomeScreen(
                user = currentUser ?: DemoData.users.first(),
                ideas = ideas,
                projects = projects,
                onOpenStrategies = { navController.navigate(Routes.STRATEGIES) },
                onCreateIdea = { navController.navigate(Routes.CREATE_IDEA) },
                onOpenProjects = { navController.navigate(Routes.PROJECTS) },
                onOpenRecognition = { navController.navigate(Routes.RECOGNITION) },
                onLogout = ::logout,
            )
        }

        composable(Routes.MANAGER_HOME) {
            ManagerHomeScreen(
                user = currentUser ?: DemoData.users[1],
                ideas = ideas,
                projects = projects,
                onOpenStrategies = { navController.navigate(Routes.STRATEGIES) },
                onReviewIdeas = { navController.navigate(Routes.IDEA_REVIEW) },
                onOpenProjects = { navController.navigate(Routes.PROJECTS) },
                onOpenRecognition = { navController.navigate(Routes.RECOGNITION) },
                onLogout = ::logout,
            )
        }

        composable(Routes.LEADER_HOME) {
            LeaderHomeScreen(
                user = currentUser ?: DemoData.users[2],
                ideas = ideas,
                projects = projects,
                onManageStrategies = { navController.navigate(Routes.STRATEGIES) },
                onOpenProjects = { navController.navigate(Routes.PROJECTS) },
                onOpenDashboard = { navController.navigate(Routes.DASHBOARD) },
                onOpenRecognition = { navController.navigate(Routes.RECOGNITION) },
                onLogout = ::logout,
            )
        }

        composable(Routes.STRATEGIES) {
            StrategyListScreen(
                strategies = strategies,
                canManage = currentUser?.role == UserRole.Leader,
                onCreateStrategy = {
                    strategies.add(
                        0,
                        Strategy(
                            id = "strategy-${strategies.size + 1}",
                            title = "Eficiência operacional",
                            description = "Direcionamento para reduzir retrabalho, custos e tempo improdutivo nas operações.",
                            division = currentUser?.division ?: BusinessDivision.Holding,
                        ),
                    )
                },
                onDeleteStrategy = { strategy -> strategies.removeAll { it.id == strategy.id } },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.CREATE_IDEA) {
            CreateIdeaScreen(
                user = currentUser ?: DemoData.users.first(),
                strategies = strategies,
                onSubmit = { draft ->
                    val user = currentUser ?: DemoData.users.first()
                    ideas.add(
                        0,
                        AppFactories.ideaFromDraft(
                            draft = draft,
                            authorName = user.name,
                            id = "idea-${ideas.size + 1}",
                        ),
                    )
                    navController.popBackStack()
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.IDEA_REVIEW) {
            IdeaReviewScreen(
                ideas = ideas,
                onReject = { idea -> ideas.replace(idea.copy(status = IdeaStatus.Rejected)) },
                onApprove = { idea -> ideas.replace(idea.copy(status = IdeaStatus.Approved)) },
                onConvertToProject = { idea ->
                    val manager = currentUser ?: DemoData.users[1]
                    projects.add(
                        0,
                        AppFactories.projectFromIdea(
                            idea = idea,
                            managerName = manager.name,
                            id = "project-${projects.size + 1}",
                        ),
                    )
                    ideas.replace(idea.copy(status = IdeaStatus.ConvertedToProject))
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.PROJECTS) {
            ProjectListScreen(
                projects = projects,
                canEdit = currentUser?.role == UserRole.Manager,
                onCreateProject = {
                    val manager = currentUser ?: DemoData.users[1]
                    projects.add(
                        0,
                        Project(
                            id = "project-${projects.size + 1}",
                            title = "Nova iniciativa estratégica",
                            sourceIdeaTitle = "Cadastro manual do gestor",
                            division = manager.division,
                            responsible = manager.name,
                            status = ProjectStatus.Planning,
                            investment = 0.0,
                            expectedReturn = 0.0,
                            costReduction = 0.0,
                            productivityGain = 0,
                            progress = 5,
                        ),
                    )
                },
                onAdvanceProject = { project ->
                    val nextProgress = (project.progress + 15).coerceAtMost(100)
                    val nextStatus = when {
                        nextProgress >= 100 -> ProjectStatus.Completed
                        nextProgress >= 75 -> ProjectStatus.Validation
                        nextProgress >= 25 -> ProjectStatus.Running
                        else -> ProjectStatus.Planning
                    }
                    projects.replace(project.copy(progress = nextProgress, status = nextStatus))
                },
                onBack = { navController.popBackStack() },
            )
        }

        composable(Routes.DASHBOARD) {
            DashboardScreen(summary = projects.toDashboardSummary(ideas), onBack = { navController.popBackStack() })
        }

        composable(Routes.RECOGNITION) {
            RecognitionScreen(onBack = { navController.popBackStack() })
        }
    }
}

private fun MutableList<Idea>.replace(updated: Idea) {
    val index = indexOfFirst { it.id == updated.id }
    if (index >= 0) this[index] = updated
}

private fun MutableList<Project>.replace(updated: Project) {
    val index = indexOfFirst { it.id == updated.id }
    if (index >= 0) this[index] = updated
}

private fun List<Project>.toDashboardSummary(ideas: List<Idea>): DashboardSummary {
    return DashboardSummary(
        totalIdeas = ideas.size,
        approvedIdeas = ideas.count { it.status == IdeaStatus.Approved || it.status == IdeaStatus.ConvertedToProject },
        activeProjects = count { it.status != ProjectStatus.Completed && it.status != ProjectStatus.Canceled },
        completedProjects = count { it.status == ProjectStatus.Completed },
        totalInvestment = sumOf { it.investment },
        expectedReturn = sumOf { it.expectedReturn },
        costReduction = sumOf { it.costReduction },
        averageProductivityGain = map { it.productivityGain }.average().takeIf { !it.isNaN() }?.toInt() ?: 0,
    )
}
