package com.example.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mail
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.model.AppLanguage
import com.example.model.BilingualText
import com.example.model.ServiceItem
import com.example.ui.components.KevivTopBar
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.ExploreAiScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.theme.DeepCyanContainer
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.ElevatedSlate
import com.example.ui.theme.IceWhite
import com.example.ui.theme.ObsidianBg
import com.example.viewmodel.AiToolsViewModel
import com.example.viewmodel.StudioViewModel
import kotlinx.coroutines.launch
import kotlinx.serialization.Serializable

@Serializable
object RouteHome

@Serializable
object RouteServices

@Serializable
object RouteExploreAi

@Serializable
object RouteContact

private data class TopLevelDestination(
    val route: Any,
    val label: BilingualText,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val topLevelDestinations = listOf(
    TopLevelDestination(
        route = RouteHome,
        label = BilingualText("Home", "होम"),
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
        testTag = "nav_home"
    ),
    TopLevelDestination(
        route = RouteServices,
        label = BilingualText("Services", "सेवाएँ"),
        selectedIcon = Icons.Filled.GridView,
        unselectedIcon = Icons.Outlined.GridView,
        testTag = "nav_services"
    ),
    TopLevelDestination(
        route = RouteExploreAi,
        label = BilingualText("Explore AI", "AI दुनिया"),
        selectedIcon = Icons.Filled.AutoAwesome,
        unselectedIcon = Icons.Outlined.AutoAwesome,
        testTag = "nav_explore_ai"
    ),
    TopLevelDestination(
        route = RouteContact,
        label = BilingualText("Contact", "संपर्क"),
        selectedIcon = Icons.Filled.Mail,
        unselectedIcon = Icons.Outlined.Mail,
        testTag = "nav_contact"
    )
)

@Composable
fun KevivStudioApp(
    studioViewModel: StudioViewModel = viewModel(),
    aiViewModel: AiToolsViewModel = viewModel()
) {
    val language by studioViewModel.language.collectAsStateWithLifecycle()
    val bookmarkedIds by studioViewModel.bookmarkedIds.collectAsStateWithLifecycle()
    val selectedCategory by studioViewModel.selectedCategory.collectAsStateWithLifecycle()
    val contactForm by studioViewModel.contactForm.collectAsStateWithLifecycle()

    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var pendingServiceDetail by remember { mutableStateOf<ServiceItem?>(null) }

    val navigateTopLevel: (Any) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val showSnackbar: (String) -> Unit = { message ->
        scope.launch {
            snackbarHostState.showSnackbar(message)
        }
    }

    com.example.ui.theme.KevivAiTheme(language = language) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                containerColor = ObsidianBg,
                contentWindowInsets = WindowInsets(0, 0, 0, 0),
                topBar = {
                    KevivTopBar(
                        language = language,
                        onToggleLanguage = studioViewModel::toggleLanguage
                    )
                },
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    if (!useRail) {
                        NavigationBar(
                            containerColor = ElevatedSlate,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            topLevelDestinations.forEach { dest ->
                                val selected = currentDestination?.hasRoute(dest.route::class) == true
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label.get(language)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = dest.label.get(language),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = ElectricCyan,
                                        selectedTextColor = ElectricCyan,
                                        indicatorColor = DeepCyanContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail) {
                        NavigationRail(
                            containerColor = ElevatedSlate
                        ) {
                            topLevelDestinations.forEach { dest ->
                                val selected = currentDestination?.hasRoute(dest.route::class) == true
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTopLevel(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label.get(language)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = dest.label.get(language),
                                            maxLines = 1
                                        )
                                    },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = ElectricCyan,
                                        selectedTextColor = ElectricCyan,
                                        indicatorColor = DeepCyanContainer,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag(dest.testTag)
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        NavHost(
                            navController = navController,
                            startDestination = RouteHome
                        ) {
                            composable<RouteHome> {
                                HomeScreen(
                                    language = language,
                                    onNavigateExploreAi = { navigateTopLevel(RouteExploreAi) },
                                    onNavigateServices = { navigateTopLevel(RouteServices) },
                                    onNavigateContact = { navigateTopLevel(RouteContact) },
                                    onSelectService = { service ->
                                        pendingServiceDetail = service
                                        navigateTopLevel(RouteServices)
                                    }
                                )
                            }
                            composable<RouteServices> {
                                ServicesScreen(
                                    language = language,
                                    initialSelectedService = pendingServiceDetail,
                                    onClearInitialService = { pendingServiceDetail = null },
                                    onRequestService = { service ->
                                        studioViewModel.preselectServiceForContact(service.id)
                                        navigateTopLevel(RouteContact)
                                    }
                                )
                            }
                            composable<RouteExploreAi> {
                                ExploreAiScreen(
                                    language = language,
                                    isOnline = studioViewModel.isNetworkAvailable(),
                                    bookmarkedIds = bookmarkedIds,
                                    selectedCategory = selectedCategory,
                                    onSelectCategory = studioViewModel::selectCategory,
                                    onToggleBookmark = studioViewModel::toggleBookmark,
                                    aiViewModel = aiViewModel,
                                    onShowSnackbar = showSnackbar
                                )
                            }
                            composable<RouteContact> {
                                ContactScreen(
                                    language = language,
                                    formState = contactForm,
                                    onNameChange = studioViewModel::updateContactName,
                                    onContactInfoChange = studioViewModel::updateContactInfo,
                                    onServiceSelect = studioViewModel::updateSelectedService,
                                    onBriefChange = studioViewModel::updateProjectBrief,
                                    onValidateInquiry = studioViewModel::validateAndFormatInquiry,
                                    onShowSnackbar = showSnackbar
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
