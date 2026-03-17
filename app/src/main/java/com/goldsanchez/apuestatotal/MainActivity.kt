package com.goldsanchez.apuestatotal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.goldsanchez.apuestatotal.ui.BetViewModel
import com.goldsanchez.apuestatotal.ui.screens.BetDetailScreen
import com.goldsanchez.apuestatotal.ui.screens.HomeScreen
import com.goldsanchez.apuestatotal.ui.screens.ProfileScreen
import com.goldsanchez.apuestatotal.ui.theme.ApuestatotalTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: BetViewModel = hiltViewModel()

            ApuestatotalTheme {
                MainApp(viewModel)
            }
        }
    }
}

@Composable
fun MainApp(viewModel: BetViewModel) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    MainAppShell(
        currentDestination = currentDestination,
        onNavigate = { route ->
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        },
        content = { modifier ->
            NavHost(
                navController = navController,
                startDestination = Screen.Home.route,
                modifier = modifier
            ) {
                composable(Screen.Home.route) { HomeScreen(viewModel) }
                composable(Screen.Profile.route) { 
                    ProfileScreen(viewModel) { betId ->
                        navController.navigate("detail/$betId")
                    }
                }
                composable(
                    route = "detail/{betId}",
                    arguments = listOf(navArgument("betId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val betId = backStackEntry.arguments?.getInt("betId") ?: 0
                    BetDetailScreen(betId, viewModel) {
                        navController.popBackStack()
                    }
                }
            }
        }
    )
}

@Composable
fun MainAppShell(
    currentDestination: NavDestination?,
    onNavigate: (String) -> Unit,
    content: @Composable (Modifier) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(1f)) {
            content(Modifier.fillMaxSize())
        }

        if (currentDestination?.route != "detail/{betId}") {
            NavigationBar {
                val items = listOf(Screen.Home, Screen.Profile)
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(screen.icon, contentDescription = null) },
                        label = { Text(stringResource(screen.labelResId)) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = { onNavigate(screen.route) }
                    )
                }
            }
        }
    }
}

sealed class Screen(val route: String, val labelResId: Int, val icon: androidx.compose.ui.graphics.vector.ImageVector) {
    object Home : Screen("home", R.string.home, Icons.Default.Home)
    object Profile : Screen("profile", R.string.profile, Icons.Default.Person)
}

@Preview(showBackground = true)
@Composable
fun MainAppPreview() {
    ApuestatotalTheme {
        MainAppShell(
            currentDestination = null,
            onNavigate = {},
            content = { modifier ->
                Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(stringResource(R.string.main_app_preview))
                }
            }
        )
    }
}
