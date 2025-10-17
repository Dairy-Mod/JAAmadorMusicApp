package com.example.musicapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.core.os.bundleOf
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.musicapp.data.model.AlbumArg
import com.example.musicapp.ui.detail.DetailScreen
import com.example.musicapp.ui.home.HomeScreen

object Routes {
    const val HOME = "home"
    const val DETAIL = "detail"
    const val ARG_ALBUM = "albumArg"
}

@Composable
fun AppNav(navController: NavHostController = rememberNavController()) {
    NavHost(navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(
                onAlbumClick = { id ->
                    val arg = AlbumArg(id) // Serializable
                    // Guardo en el entry actual (HOME) antes de navegar
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set(Routes.ARG_ALBUM, arg)

                    navController.navigate(Routes.DETAIL)
                }
            )
        }

        composable(Routes.DETAIL) { entry ->
            // En el destino lees desde el entry ANTERIOR (HOME)
            val arg = navController.previousBackStackEntry
                ?.savedStateHandle
                ?.get<AlbumArg>(Routes.ARG_ALBUM)

            DetailScreen(
                albumId = arg?.id.orEmpty(),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
