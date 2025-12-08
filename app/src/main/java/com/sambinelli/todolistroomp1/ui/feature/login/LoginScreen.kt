package com.sambinelli.todolistroomp1.ui.feature.login

import android.provider.ContactsContract
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sambinelli.todolistroomp1.data.TodoDatabaseProvider
import com.sambinelli.todolistroomp1.data.UserRepositoryImpl
import com.sambinelli.todolistroomp1.navigation.AddEditRoute
import com.sambinelli.todolistroomp1.navigation.AddUserRoute
import com.sambinelli.todolistroomp1.navigation.ListRouteTreino
import com.sambinelli.todolistroomp1.ui.UiEvent
import com.sambinelli.todolistroomp1.ui.feature.addedit.AddEditEvent

@Composable
fun LoginScreen(
    navigateToAddEditScreen: (id: Long?) -> Unit
) {

    val context = LocalContext.current.applicationContext
    val database = TodoDatabaseProvider.provide(context)
    val repository = UserRepositoryImpl(
        dao = database.userDao
    )
    val viewModel = viewModel<LoginViewModelUser> {
        LoginViewModelUser(
            repository = repository
        )
    }

    val email = viewModel.email
    val senha = viewModel.senha

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { uiEvent ->
            when (uiEvent) {
                is UiEvent.ShowSnackbar -> {
                }

                UiEvent.NavigateBack -> {
                }

                is UiEvent.Navigate<*> -> {
                    when (uiEvent.route) {
                        is ListRouteTreino -> {
                            navigateToAddEditScreen(uiEvent.route.id)
                        }

                        //is AddUserRoute -> {
                        //    navigateToAddEditScreen(uiEvent.route.id)
                        //}
                    }
                }
            }
        }
    }

    TelaLogin(
        email = email,
        senha = senha,
        onEvent = {
            viewModel.onEvent(it)
        }
    )
}

@Composable
fun TelaLogin(
    email: String?,
    senha: String?,
    onEvent: (LoginEventUser) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Login",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = email?: "",
            onValueChange = {
                onEvent(
                    LoginEventUser.EmailChanged(it)
                )
            },
            label = { Text("Email") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = senha?: "",
            onValueChange = {
                onEvent(
                    LoginEventUser.SenhaChanged(it)
                )
            },
            label = { Text("Senha") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                onEvent(LoginEventUser.Logar(email?: "", senha?: ""))
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Entrar")
        }

        Spacer(modifier = Modifier.height(12.dp))

        TextButton(
            onClick = {

            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar-se")
        }
    }
}

