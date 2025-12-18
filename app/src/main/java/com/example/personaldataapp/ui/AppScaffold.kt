package com.example.personaldataapp.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.personaldataapp.ui.screens.AddScreen
import com.example.personaldataapp.ui.screens.DeleteScreen
import com.example.personaldataapp.ui.screens.HomeScreen
import com.example.personaldataapp.ui.screens.ListScreen
import com.example.personaldataapp.vm.PersonViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppScaffold(navController: NavHostController, vm: PersonViewModel) {

    val items = listOf(Route.Add, Route.List, Route.Delete)
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when (currentRoute) {
                            Route.Add.path -> "Dodaj osobę"
                            Route.List.path -> "Lista osób"
                            Route.Delete.path -> "Usuń osobę"
                            else -> ""
                        }
                    )
                },
                navigationIcon = {
                    if (currentRoute != Route.Home.path) {
                        IconButton(onClick = { navController.popBackStack() }) {
                            Icon(
                                imageVector = Icons.Default.ArrowBack,
                                contentDescription = "Wstecz"
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface,
                    navigationIconContentColor = MaterialTheme.colorScheme.primary
                )
            )
        },

        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface
            ) {
                items.forEach { item ->
                    NavigationBarItem(
                        selected = currentRoute == item.path,
                        onClick = {
                            navController.navigate(item.path) {
                                launchSingleTop = true
                                restoreState = true
                                popUpTo(Route.Home.path) { saveState = true }
                            }
                        },
                        label = {
                            Text(
                                text = item.label,
                                style = MaterialTheme.typography.labelMedium
                            )
                        },
                        icon = {},
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            indicatorColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    )
                }
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Route.Home.path,
            modifier = Modifier.padding(padding)
        ) {
            composable(Route.Home.path) { HomeScreen(navController) }
            composable(Route.Add.path) { AddScreen(vm) }
            composable(Route.List.path) { ListScreen(vm) }
            composable(Route.Delete.path) { DeleteScreen(vm) }
        }
    }
}
