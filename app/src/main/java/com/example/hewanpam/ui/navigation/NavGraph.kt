package com.example.hewanpam.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.hewanpam.ui.screen.dashboard.DashboardScreen
import com.example.hewanpam.ui.screen.hewan.HewanDetailScreen
import com.example.hewanpam.ui.screen.hewan.HewanFormScreen
import com.example.hewanpam.ui.screen.hewan.HewanScreen
import com.example.hewanpam.ui.screen.laporan.LaporanDetailScreen
import com.example.hewanpam.ui.screen.laporan.LaporanScreen
import com.example.hewanpam.ui.screen.login.LoginScreen
import com.example.hewanpam.ui.screen.perawatan.PerawatanDetailScreen
import com.example.hewanpam.ui.screen.register.RegisterScreen
import com.example.hewanpam.viewmodel.HewanViewModel
import com.example.hewanpam.ui.screen.perawatan.PerawatanScreen
import com.example.hewanpam.ui.screen.perawatan.PerawatanFormScreen
import com.example.hewanpam.ui.screen.welcome.WelcomeScreen
import com.example.hewanpam.viewmodel.AuthViewModel
import com.example.hewanpam.viewmodel.PerawatanViewModel

@Composable
fun NavGraph(
) {
    val navController = rememberNavController()
    val hewanViewModel: HewanViewModel = viewModel()
    val perawatanViewModel: PerawatanViewModel = viewModel()
    val authViewModel: AuthViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "welcome"
    ) {

        composable("welcome") {
            WelcomeScreen(
                onMasuk = {
                    navController.navigate("login") {
                    }
                }
            )
        }

        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onRegister = {
                    navController.navigate("register")
                },
                onBack = {
                    navController.navigate("welcome")
                },
                viewModel = authViewModel
            )
        }

        composable("register") {
            RegisterScreen(
                onSuccess = { navController.popBackStack() },
                onBackToLogin = { navController.popBackStack() }
            )
        }

        composable("dashboard") {
            DashboardScreen(
                onHewan = {
                    navController.navigate("hewan")
                },
                onPerawatan = {
                    navController.navigate("perawatan")
                },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onLaporanScreen = {
                    navController.navigate("laporan")
                },
                authViewModel = authViewModel
            )
        }

        composable("hewan") {
            HewanScreen(
                viewModel = hewanViewModel,
                onBack = { navController.popBackStack() },
                onAdd = {
                    hewanViewModel.resetForm()
                    navController.navigate("hewan_form")
                },
                onEdit = {
                    navController.navigate("hewan_form")
                },
                navController = navController
            )
        }

        composable("hewan_form") {
            HewanFormScreen(
                viewModel = hewanViewModel,
                onSuccess = { navController.popBackStack() }
            )
        }

        composable("perawatan") {
            PerawatanScreen(
                viewModel = perawatanViewModel,
                onBack = { navController.popBackStack() },
                onAdd = {
                    perawatanViewModel.reset()
                    navController.navigate("perawatan_form")
                },
                onEdit = {
                    navController.navigate("perawatan_form")
                },
                navController = navController
            )
        }

        composable("perawatan_form") {
            PerawatanFormScreen(
                viewModel = perawatanViewModel,
                onBack = { navController.popBackStack() },
                onSuccess = {
                    navController.popBackStack()
                }
            )
        }

        composable("laporan") {
            LaporanScreen(
                navController = navController,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "hewan_detail/{idHewan}",
            arguments = listOf(navArgument("idHewan") { type = NavType.IntType })
        ) { backStackEntry ->
            val idHewan = backStackEntry.arguments!!.getInt("idHewan")

            HewanDetailScreen(
                idHewan = idHewan,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "laporan_detail/{idHewan}",
            arguments = listOf(navArgument("idHewan") { type = NavType.IntType })
        ) { backStackEntry ->
            val idHewan = backStackEntry.arguments!!.getInt("idHewan")

            LaporanDetailScreen(
                laporanId = idHewan,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "perawatan_detail/{idHewan}",
            arguments = listOf(navArgument("idHewan") { type = NavType.IntType })
        ) { backStackEntry ->
            val idHewan = backStackEntry.arguments!!.getInt("idHewan")

            PerawatanDetailScreen(
                laporanId = idHewan,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
