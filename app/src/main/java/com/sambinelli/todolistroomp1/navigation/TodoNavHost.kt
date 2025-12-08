package com.sambinelli.todolistroomp1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.sambinelli.todolistroomp1.ui.feature.addedit.AddEditScreen
import com.sambinelli.todolistroomp1.ui.feature.addedit.AddEditScreenTreino
import com.sambinelli.todolistroomp1.ui.feature.list.ListScreen
import com.sambinelli.todolistroomp1.ui.feature.list.ListScreenExercicio
import com.sambinelli.todolistroomp1.ui.feature.list.ListScreenTreino
import com.sambinelli.todolistroomp1.ui.feature.login.LoginScreen
import com.sambinelli.todolistroomp1.ui.feature.login.RegisterScreen
import kotlinx.serialization.Serializable

@Serializable
object ListRoute

@Serializable
object LoginScreenRoute

@Serializable
object AddUserRoute

@Serializable
data class AddEditRoute(val id: Long? = null)

@Serializable
data class AddEditRouteTreino(val id: Long? = null)

@Serializable
data class ListRouteTreino(val idUser: Long, val id: Long? = null)

@Serializable
data class ListRouteExercicio(val id: Long)

@Composable
fun TodoNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = ListRoute) {
        composable<LoginScreenRoute> {
            ListScreen(
                navigateToAddEditScreen = { id ->
                    navController.navigate(ListRouteTreino(idUser = 1,  id = id))
                }
            )
        }

        composable<ListRoute> {
            LoginScreen(
                navigateToAddEditScreen = { id ->
                    navController.navigate(ListRouteTreino(idUser = 1,  id = id))
                }
            )
        }

        composable<AddEditRoute> { backStackEntry ->
            val addEditRoute = backStackEntry.toRoute<AddEditRoute>()
            AddEditScreen(
                id = addEditRoute.id,
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<AddUserRoute> { backStackEntry ->
            val addEditRoute = backStackEntry.toRoute<AddUserRoute>()
            RegisterScreen(
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<ListRouteTreino> { backStackEntry ->
            val valroute = backStackEntry.toRoute<ListRouteTreino>()
            ListScreenTreino(
                idUser = valroute.idUser,
                navigateToAddEditScreen = { id ->
                    navController.navigate(AddEditRouteTreino(id = id))
                },
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<ListRouteExercicio> { backStackEntry ->
            val valroute = backStackEntry.toRoute<ListRouteExercicio>()
            ListScreenExercicio(
                id = valroute.id,
                navigateToAddEditScreen = { id ->
                    navController.navigate(AddEditRouteTreino(id = id))
                },
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<AddEditRouteTreino> { backStackEntry ->
            val addEditRoute = backStackEntry.toRoute<AddEditRouteTreino>()
            AddEditScreenTreino(
                id = addEditRoute.id,
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}


