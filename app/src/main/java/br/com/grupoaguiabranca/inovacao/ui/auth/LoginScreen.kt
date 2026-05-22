package br.com.grupoaguiabranca.inovacao.ui.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import br.com.grupoaguiabranca.inovacao.R
import br.com.grupoaguiabranca.inovacao.domain.model.User
import br.com.grupoaguiabranca.inovacao.ui.components.PrimaryButton
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBackground
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlack
import br.com.grupoaguiabranca.inovacao.ui.theme.GabBlue
import br.com.grupoaguiabranca.inovacao.ui.theme.GabNavy
import br.com.grupoaguiabranca.inovacao.ui.theme.GabWhite

@Composable
fun LoginScreen(
    users: List<User>,
    onLogin: (User) -> Unit,
) {
    var email by remember { mutableStateOf("operador@grupoaguiabranca.com.br") }
    var password by remember { mutableStateOf("123456") }
    var error by remember { mutableStateOf<String?>(null) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(GabBackground),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .background(GabNavy)
                .padding(horizontal = 22.dp, vertical = 26.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Card(
                shape = RoundedCornerShape(28.dp),
                colors = CardDefaults.cardColors(containerColor = GabWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 12.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Image(
                    painter = painterResource(R.drawable.logo_gab_login),
                    contentDescription = "Grupo Águia Branca",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(22.dp),
                )
            }

            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "Ecossistema\nde inovação.",
                    color = GabWhite,
                    style = MaterialTheme.typography.headlineLarge,
                )
                Text(
                    text = "Uma central mobile para transformar dores operacionais em projetos, indicadores e reconhecimento.",
                    color = GabWhite.copy(alpha = 0.86f),
                    style = MaterialTheme.typography.bodyLarge,
                )
            }

            Card(
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = GabWhite),
                elevation = CardDefaults.cardElevation(defaultElevation = 16.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Column(
                    modifier = Modifier.padding(22.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Text("Entrar", style = MaterialTheme.typography.titleLarge, color = GabBlack)
                    OutlinedTextField(
                        value = email,
                        onValueChange = {
                            email = it
                            error = null
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("E-mail corporativo") },
                        singleLine = true,
                        shape = RoundedCornerShape(18.dp),
                        colors = fieldColors(),
                    )
                    OutlinedTextField(
                        value = password,
                        onValueChange = {
                            password = it
                            error = null
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Senha") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        shape = RoundedCornerShape(18.dp),
                        colors = fieldColors(),
                    )
                    error?.let {
                        Text(it, color = GabBlue, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Black)
                    }
                    PrimaryButton(
                        text = "Acessar plataforma",
                        onClick = {
                            val selected = users.firstOrNull { user ->
                                user.email.equals(email.trim(), ignoreCase = true) && password == "123456"
                            }
                            if (selected == null) {
                                error = "Credenciais demo inválidas. Use senha 123456."
                            } else {
                                onLogin(selected)
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Text(
                        text = "Dados começam vazios. Use operador, gestor ou lider com @grupoaguiabranca.com.br.",
                        color = GabBlack.copy(alpha = 0.62f),
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun fieldColors() = OutlinedTextFieldDefaults.colors(
    focusedContainerColor = GabBackground,
    unfocusedContainerColor = GabBackground,
    focusedBorderColor = GabBlue,
    unfocusedBorderColor = GabNavy.copy(alpha = 0.28f),
    focusedLabelColor = GabNavy,
    unfocusedLabelColor = GabBlack,
    cursorColor = GabBlue,
)
