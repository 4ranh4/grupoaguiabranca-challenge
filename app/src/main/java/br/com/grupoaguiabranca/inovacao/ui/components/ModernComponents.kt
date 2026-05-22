package br.com.grupoaguiabranca.inovacao.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import br.com.grupoaguiabranca.inovacao.R
import br.com.grupoaguiabranca.inovacao.domain.model.Idea
import br.com.grupoaguiabranca.inovacao.domain.model.Project
import br.com.grupoaguiabranca.inovacao.domain.model.User
import br.com.grupoaguiabranca.inovacao.domain.model.UserRole
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBackground
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlack
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlue
import br.com.grupoaguiabranca.inovacao.ui.theme.GabNavy
import br.com.grupoaguiabranca.inovacao.ui.theme.GabWhite
import java.text.NumberFormat
import java.util.Locale

@Composable
fun BrandLogo(
    modifier: Modifier = Modifier,
    @DrawableRes logo: Int = R.drawable.logo_gab_square,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(GabWhite)
            .padding(8.dp),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = painterResource(logo),
            contentDescription = "Grupo Águia Branca",
            contentScale = ContentScale.Fit,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
fun ModernTopBar(
    title: String,
    subtitle: String,
    onBack: (() -> Unit)? = null,
    onLogout: (() -> Unit)? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(GabNavy)
            .padding(horizontal = 14.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Voltar", tint = GabWhite)
            }
        } else {
            BrandLogo(modifier = Modifier.size(48.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(title, color = GabWhite, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Text(subtitle, color = GabWhite.copy(alpha = 0.78f), style = MaterialTheme.typography.labelLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        if (onLogout != null) {
            IconButton(onClick = onLogout) {
                Icon(Icons.Default.Logout, contentDescription = "Sair", tint = GabWhite)
            }
        }
    }
}

@Composable
fun DashboardHero(
    user: User,
    primaryValue: String,
    primaryLabel: String,
    activeProjects: Int,
    onLogout: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(bottomStart = 34.dp, bottomEnd = 34.dp))
            .background(GabNavy)
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            BrandLogo(modifier = Modifier.size(62.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("INOVAGAB", color = GabWhite, style = MaterialTheme.typography.titleLarge)
                Text("Grupo Águia Branca", color = GabWhite.copy(alpha = 0.78f), style = MaterialTheme.typography.labelLarge)
            }
            Pill(user.role.displayName, dark = false)
            IconButton(onClick = onLogout) {
                Icon(Icons.Default.Logout, contentDescription = "Sair", tint = GabWhite)
            }
        }
        Text("Olá,\n${user.name.substringBefore(' ')}", color = GabWhite, style = MaterialTheme.typography.headlineLarge)
        Text(user.role.description, color = GabWhite.copy(alpha = 0.82f), style = MaterialTheme.typography.bodyLarge)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            MetricCard(
                label = "Valor em inovação",
                value = primaryValue,
                helper = primaryLabel,
                modifier = Modifier.weight(1.15f),
                dark = true,
                blue = true,
            )
            MetricCard(
                label = "Projetos ativos",
                value = activeProjects.toString(),
                helper = "em acompanhamento",
                modifier = Modifier.weight(0.85f),
            )
        }
    }
}

@Composable
fun MetricCard(
    label: String,
    value: String,
    helper: String,
    modifier: Modifier = Modifier,
    dark: Boolean = false,
    blue: Boolean = false,
) {
    val container = when {
        blue -> GabBlue
        dark -> GabNavy
        else -> GabWhite
    }
    val content = if (dark || blue) GabWhite else GabBlack
    Card(
        modifier = modifier.height(124.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = container),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Text(label, color = content.copy(alpha = 0.78f), style = MaterialTheme.typography.labelLarge, maxLines = 2)
            Column {
                Text(value, color = content, style = MaterialTheme.typography.headlineMedium, maxLines = 1)
                Text(helper, color = content.copy(alpha = 0.72f), style = MaterialTheme.typography.bodyMedium, maxLines = 2)
            }
        }
    }
}

@Composable
fun ActionTile(
    icon: ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .height(96.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = GabWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Icon(icon, contentDescription = null, tint = GabNavy)
            Text(label, style = MaterialTheme.typography.labelLarge, color = GabBlack, maxLines = 2)
        }
    }
}

@Composable
fun EmptyStateCard(
    title: String,
    description: String,
    actionLabel: String,
    onAction: () -> Unit,
) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = GabWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 10.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(GabNavy),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Default.Lightbulb, contentDescription = null, tint = GabWhite)
            }
            Text(title, style = MaterialTheme.typography.titleLarge, color = GabBlack)
            Text(description, style = MaterialTheme.typography.bodyMedium, color = GabBlack.copy(alpha = 0.68f))
            PrimaryButton(text = actionLabel, onClick = onAction)
        }
    }
}

@Composable
fun PrimaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(
        onClick = onClick,
        modifier = modifier.height(52.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(containerColor = GabBlue, contentColor = GabWhite),
    ) {
        Text(text, fontWeight = FontWeight.Black)
    }
}

@Composable
fun SecondaryButton(text: String, onClick: () -> Unit, modifier: Modifier = Modifier, enabled: Boolean = true) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(containerColor = GabBackground, contentColor = GabBlack),
    ) {
        Text(text, fontWeight = FontWeight.Black)
    }
}

@Composable
fun Pill(text: String, dark: Boolean = true) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(if (dark) GabNavy else GabWhite.copy(alpha = 0.14f))
            .padding(horizontal = 12.dp, vertical = 7.dp),
    ) {
        Text(text, color = if (dark) GabWhite else GabWhite, style = MaterialTheme.typography.labelLarge)
    }
}

@Composable
fun ModernBottomBar(
    role: UserRole,
    selected: String,
    onHome: () -> Unit,
    onIdea: () -> Unit,
    onProjects: () -> Unit,
    onRecognition: () -> Unit,
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp, vertical = 10.dp),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = GabWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 14.dp),
    ) {
        Row(modifier = Modifier.padding(8.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            BottomItem(Icons.Default.Home, "Início", selected == "home", onHome, Modifier.weight(1f))
            BottomItem(if (role == UserRole.Manager) Icons.Default.Lightbulb else Icons.Default.AddCircle, if (role == UserRole.Manager) "Ideias" else "Nova", selected == "ideas", onIdea, Modifier.weight(1f))
            BottomItem(Icons.Default.Work, "Projetos", selected == "projects", onProjects, Modifier.weight(1f))
            BottomItem(Icons.Default.EmojiEvents, "Trilha", selected == "recognition", onRecognition, Modifier.weight(1f))
        }
    }
}

@Composable
private fun BottomItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .height(56.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(if (selected) GabNavy else Color.Transparent)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(icon, contentDescription = label, tint = if (selected) GabWhite else GabBlack, modifier = Modifier.size(21.dp))
        Text(label, color = if (selected) GabWhite else GabBlack, style = MaterialTheme.typography.labelLarge, maxLines = 1)
    }
}

@Composable
fun IdeaPreviewCard(idea: Idea) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = GabWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Pill(idea.status.displayName)
                Text(idea.title, style = MaterialTheme.typography.titleMedium, color = GabBlack)
                Text(idea.problem, style = MaterialTheme.typography.bodyMedium, color = GabBlack.copy(alpha = 0.68f), maxLines = 3)
                Text("${idea.division.displayName} · ${idea.strategyTitle}", style = MaterialTheme.typography.labelLarge, color = GabBlack)
            }
            Box(
                modifier = Modifier
                    .size(66.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .background(GabBlue),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(idea.innovationScore.toString(), color = GabWhite, style = MaterialTheme.typography.titleLarge)
                    Text("Radar", color = GabWhite, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@Composable
fun ProjectPreviewCard(project: Project, showProgress: Boolean = true) {
    val currency = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = GabWhite),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Pill(project.status.displayName)
                Text("${project.progress}%", style = MaterialTheme.typography.labelLarge, color = GabBlack)
            }
            Text(project.title, style = MaterialTheme.typography.titleMedium, color = GabBlack)
            Text("Origem: ${project.sourceIdeaTitle}", style = MaterialTheme.typography.bodyMedium, color = GabBlack.copy(alpha = 0.68f))
            if (showProgress) {
                LinearProgressIndicator(
                    progress = { project.progress / 100f },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(999.dp)),
                    color = GabBlue,
                    trackColor = GabBackground,
                )
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Investimento", style = MaterialTheme.typography.labelLarge, color = GabBlack.copy(alpha = 0.64f))
                    Text(currency.format(project.investment), style = MaterialTheme.typography.labelLarge, color = GabBlack)
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Retorno", style = MaterialTheme.typography.labelLarge, color = GabBlack.copy(alpha = 0.64f))
                    Text(currency.format(project.expectedReturn), style = MaterialTheme.typography.labelLarge, color = GabBlack)
                }
            }
        }
    }
}
