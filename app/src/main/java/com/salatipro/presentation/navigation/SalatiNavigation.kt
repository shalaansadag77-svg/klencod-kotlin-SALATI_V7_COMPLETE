package com.salatipro.presentation.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.salatipro.presentation.MainViewModel
import com.salatipro.presentation.adhkar.AdhkarScreen
import com.salatipro.presentation.adhkar.TasbihScreen
import com.salatipro.presentation.ai.SalatiAiScreen
import com.salatipro.presentation.home.HomeScreen
import com.salatipro.presentation.more.*
import com.salatipro.presentation.qibla.QiblaScreen
import com.salatipro.presentation.quran.QuranPlayerScreen
import com.salatipro.presentation.quran.QuranScreen
import com.salatipro.presentation.quran.SurahReaderScreen
import com.salatipro.presentation.splash.SplashScreen
import com.salatipro.presentation.v7.*
import com.salatipro.presentation.worship.HifzCenterScreen
import com.salatipro.presentation.worship.WorshipCenterScreen

private data class BottomNavTab(val route: String, val label: String, val icon: ImageVector)

@Composable
fun SalatiProApp(
    viewModel: MainViewModel,
    initialAdhkarCategory: String? = null,
    onConsumeAdhkarCategory: () -> Unit = {}
) {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val banner by viewModel.statusBanner.collectAsState()
    var activeAdhkarDeepLink by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(banner) {
        banner?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.clearStatusBanner()
        }
    }

    LaunchedEffect(initialAdhkarCategory) {
        if (!initialAdhkarCategory.isNullOrBlank()) {
            activeAdhkarDeepLink = initialAdhkarCategory
            navController.navigate("adhkar") {
                launchSingleTop = true
            }
            onConsumeAdhkarCategory()
        }
    }

    val tabs = listOf(
        BottomNavTab("home", "الرئيسية", Icons.Rounded.Home),
        BottomNavTab("qibla", "القبلة", Icons.Rounded.Explore),
        BottomNavTab("quran", "القرآن", Icons.Rounded.MenuBook),
        BottomNavTab("adhkar", "الأذكار", Icons.Rounded.AutoStories),
        BottomNavTab("more", "المزيد", Icons.Rounded.GridView)
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showBottomBar = tabs.any { it.route == currentRoute }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (showBottomBar) {
                Surface(
                    color = MaterialTheme.colorScheme.surface,
                    shadowElevation = 12.dp,
                    tonalElevation = 4.dp,
                    shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .navigationBarsPadding()
                            .padding(horizontal = 10.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        tabs.forEach { tab ->
                            val selected = currentRoute == tab.route
                            val pillMod = if (selected) {
                                Modifier
                                    .weight(1.15f)
                                    .shadow(6.dp, RoundedCornerShape(18.dp))
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(
                                                MaterialTheme.colorScheme.primary,
                                                MaterialTheme.colorScheme.primary.copy(alpha = 0.85f)
                                            )
                                        )
                                    )
                            } else {
                                Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(16.dp))
                            }
                            Column(
                                modifier = pillMod
                                    .clickable {
                                        navController.navigate(tab.route) {
                                            popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    }
                                    .padding(vertical = 8.dp, horizontal = 4.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = tab.icon,
                                    contentDescription = tab.label,
                                    tint = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(Modifier.height(2.dp))
                                Text(
                                    text = tab.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                    color = if (selected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("splash") {
                SplashScreen(onFinished = {
                    val target = if (!activeAdhkarDeepLink.isNullOrBlank()) "adhkar" else "home"
                    navController.navigate(target) {
                        popUpTo("splash") { inclusive = true }
                    }
                })
            }
            composable("home") {
                HomeScreen(viewModel = viewModel, onNavigate = { navController.navigate(it) })
            }
            composable("quran") {
                QuranScreen(
                    viewModel = viewModel,
                    onOpenSurah = { num -> navController.navigate("surah/$num") },
                    onOpenPlayer = { num -> navController.navigate("quran_player/$num") }
                )
            }
            composable(
                route = "surah/{surahNumber}",
                arguments = listOf(navArgument("surahNumber") { type = NavType.IntType })
            ) { entry ->
                val num = entry.arguments?.getInt("surahNumber") ?: 1
                SurahReaderScreen(
                    surahNumber = num,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() },
                    onNavigateSurah = { next -> navController.navigate("surah/$next") { popUpTo("quran") } },
                    onOpenPlayer = { sNum -> navController.navigate("quran_player/$sNum") }
                )
            }
            composable(
                route = "quran_player/{surahNumber}",
                arguments = listOf(navArgument("surahNumber") { type = NavType.IntType })
            ) { entry ->
                val num = entry.arguments?.getInt("surahNumber") ?: 1
                QuranPlayerScreen(
                    surahNumber = num,
                    viewModel = viewModel,
                    onBack = { navController.popBackStack() }
                )
            }
            composable("qibla") { QiblaScreen(viewModel = viewModel) }
            composable("adhkar") {
                AdhkarScreen(
                    viewModel = viewModel,
                    onOpenTasbih = { navController.navigate("tasbih") },
                    initialCategoryId = activeAdhkarDeepLink
                )
            }
            composable("tasbih") { TasbihScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
            composable("more") { MoreScreen(onNavigate = { navController.navigate(it) }) }
            composable("calendar") { CalendarScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
            composable("ramadan") { RamadanScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
            composable("asma") { AsmaUlHusnaScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
            composable("prayer_log") { PrayerLogScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
            composable("adhan_manager") { AdhanManagerScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
            composable("settings") { SettingsScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
            composable("salati_ai") { SalatiAiScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
            composable("worship_center") {
                WorshipCenterScreen(viewModel = viewModel, onNavigate = { navController.navigate(it) })
            }
            composable("hifz_center") {
                HifzCenterScreen(
                    viewModel = viewModel,
                    onOpenPlayer = { num -> navController.navigate("quran_player/$num") },
                    onBack = { navController.popBackStack() }
                )
            }
            composable("unified_search") {
                UnifiedSearchScreen(
                    viewModel = viewModel,
                    onOpenSurah = { n -> navController.navigate("surah/$n") },
                    onBack = { navController.popBackStack() }
                )
            }
            // V7 Major Features & Extras
            composable("tawaf_sai") { TawafSaiScreen(onBack = { navController.popBackStack() }) }
            composable("khatma_planner") { KhatmaPlannerScreen(onBack = { navController.popBackStack() }) }
            composable("quran_emotions") { QuranEmotionsScreen(onBack = { navController.popBackStack() }) }
            composable("virtual_hajj") { VirtualHajjUmrahScreen(onBack = { navController.popBackStack() }) }
            composable("dua_map") { DuaMapScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
            composable("smart_hifz") { SmartHifzScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
            composable("day_with_prophet") { DayWithProphetScreen(onBack = { navController.popBackStack() }) }
            composable("v7_extras") { V7ExtrasScreen(viewModel = viewModel, onBack = { navController.popBackStack() }) }
        }
    }
}
