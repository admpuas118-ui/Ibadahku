package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.R
import com.example.data.DoaRepository
import com.example.data.api.Surah
import com.example.ui.MainViewModel
import com.example.ui.UiState

object Routes {
    const val HOME = "home"
    const val QURAN = "quran"
    const val DOA = "doa"
    const val TAHLIL = "tahlil"
    const val PUASA = "puasa"
    const val SURAH_DETAIL = "surah/{nomor}"
    fun surahDetail(nomor: Int) = "surah/$nomor"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MuslimKuApp(viewModel: MainViewModel = viewModel()) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination?.route

    val isTopLevel = currentDestination == Routes.HOME ||
                     currentDestination == Routes.QURAN ||
                     currentDestination == Routes.DOA ||
                     currentDestination == Routes.PUASA

    Scaffold(
        bottomBar = {
            if (isTopLevel || currentDestination == null) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentDestination == Routes.HOME || currentDestination == null,
                        onClick = { navController.navigate(Routes.HOME) { launchSingleTop = true } },
                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                        label = { Text("Home") }
                    )
                    NavigationBarItem(
                        selected = currentDestination == Routes.QURAN,
                        onClick = { navController.navigate(Routes.QURAN) { launchSingleTop = true } },
                        icon = { Icon(Icons.Default.Book, contentDescription = "Al-Qur'an") },
                        label = { Text("Al-Qur'an") }
                    )
                    NavigationBarItem(
                        selected = currentDestination == Routes.DOA,
                        onClick = { navController.navigate(Routes.DOA) { launchSingleTop = true } },
                        icon = { Icon(Icons.Default.List, contentDescription = "Doa & Tahlil") },
                        label = { Text("Doa") }
                    )
                    NavigationBarItem(
                        selected = currentDestination == Routes.PUASA,
                        onClick = { navController.navigate(Routes.PUASA) { launchSingleTop = true } },
                        icon = { Icon(Icons.Default.DateRange, contentDescription = "Puasa") },
                        label = { Text("Puasa") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.HOME) {
                HomeScreen(viewModel, navController)
            }
            composable(Routes.QURAN) {
                QuranScreen(viewModel, navController)
            }
            composable(Routes.DOA) {
                DoaScreen(navController)
            }
            composable(Routes.TAHLIL) {
                TahlilScreen(navController)
            }
            composable(Routes.PUASA) {
                PuasaScreen(navController)
            }
            composable(
                route = Routes.SURAH_DETAIL,
                arguments = listOf(navArgument("nomor") { type = NavType.IntType })
            ) { backStackEntry ->
                val nomor = backStackEntry.arguments?.getInt("nomor") ?: 1
                SurahDetailScreen(viewModel, nomor, navController)
            }
        }
    }
}
