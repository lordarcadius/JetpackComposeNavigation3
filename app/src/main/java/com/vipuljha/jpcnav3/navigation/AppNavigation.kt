package com.vipuljha.jpcnav3.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.vipuljha.jpcnav3.screens.DetailScreen
import com.vipuljha.jpcnav3.screens.ErrorScreen
import com.vipuljha.jpcnav3.screens.HomeScreen
import com.vipuljha.jpcnav3.utils.back
import com.vipuljha.jpcnav3.utils.open

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(Route.Home)

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            entry<Route.Home> {
                HomeScreen { id ->

                    // Original way
                    //backStack.add(Route.Detail(id = id))

                    // My extension function
                    backStack.open(Route.Detail(id = id))
                }
            }

            entry<Route.Detail> { key ->
                DetailScreen(id = key.id) {

                    // Original way
                    //backStack.removeLastOrNull()

                    // My extension function
                    backStack.back()
                }
            }

            entry<Route.Error> {
                ErrorScreen()
            }
        },
        transitionSpec = {
            slideInHorizontally(
                initialOffsetX = { it },
                animationSpec = tween(400)
            ) togetherWith slideOutHorizontally(
                targetOffsetX = { it },
                animationSpec = tween(400)
            )
        },
        predictivePopTransitionSpec = {
            fadeIn(
                animationSpec = tween(200)
            ) togetherWith fadeOut(
                animationSpec = tween(200)
            )
        }
    )
}