package com.example.aplikasiseblak.view.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.aplikasiseblak.view.HalamanAdminHome
import com.example.aplikasiseblak.view.HalamanCheckout
import com.example.aplikasiseblak.view.HalamanEdit
import com.example.aplikasiseblak.view.HalamanEntry
import com.example.aplikasiseblak.view.HalamanLevel
import com.example.aplikasiseblak.view.HalamanPorsi
import com.example.aplikasiseblak.view.HalamanRiwayat
import com.example.aplikasiseblak.view.HalamanTopping
import com.example.aplikasiseblak.view.HalamanWelcome
import com.example.aplikasiseblak.view.route.DestinasiAdminHome
import com.example.aplikasiseblak.view.route.DestinasiCheckout
import com.example.aplikasiseblak.view.route.DestinasiEdit
import com.example.aplikasiseblak.view.route.DestinasiEntry
import com.example.aplikasiseblak.view.route.DestinasiLevel
import com.example.aplikasiseblak.view.route.DestinasiPorsi
import com.example.aplikasiseblak.view.route.DestinasiRiwayat
import com.example.aplikasiseblak.view.route.DestinasiTopping
import com.example.aplikasiseblak.view.route.DestinasiWelcome
import com.example.aplikasiseblak.viewmodel.OrderViewModel
import com.example.aplikasiseblak.viewmodel.provider.PenyediaViewModel

@Composable
fun PetaNavigasi(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier,
    viewModelOrder: OrderViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiWelcome.route,
        modifier = modifier
    ) {
        // 1. Halaman Welcome
        composable(route = DestinasiWelcome.route) {
            HalamanWelcome(
                onNextButtonClicked = { navController.navigate(DestinasiPorsi.route) },
                onAdminClicked = { navController.navigate(DestinasiAdminHome.route) }
            )
        }

        // 2. Halaman Pilih Porsi
        composable(route = DestinasiPorsi.route) {
            HalamanPorsi(
                onSelectionChanged = { nama, harga ->
                    viewModelOrder.setPorsi(nama, harga)
                },
                onNextButtonClicked = { navController.navigate(DestinasiTopping.route) }
            )
        }

        // 3. Halaman Pilih Topping
        composable(route = DestinasiTopping.route) {
            HalamanTopping(
                viewModelOrder = viewModelOrder,
                onBackClick = { navController.popBackStack() },
                onNextClick = { navController.navigate(DestinasiLevel.route) }
            )
        }

        // 4. Halaman Level & Catatan
        composable(route = DestinasiLevel.route) {
            HalamanLevel(
                viewModel = viewModelOrder,
                onBackClick = { navController.popBackStack() },
                onNextClick = { navController.navigate(DestinasiCheckout.route) }
            )
        }

        // 5. Halaman Checkout (Bayar)
        composable(route = DestinasiCheckout.route) {
            HalamanCheckout(
                viewModel = viewModelOrder,
                onBackClick = { navController.popBackStack() },
                onSuccess = {
                    navController.popBackStack(DestinasiWelcome.route, inclusive = false)
                }
            )
        }

        // --- BAGIAN ADMIN ---

        // 6. Rute Admin Home (Dashboard)
        composable(route = DestinasiAdminHome.route) {
            HalamanAdminHome(
                onNavigateUp = { navController.navigate(DestinasiWelcome.route) },
                onAddEntry = { navController.navigate(DestinasiEntry.route) },
                onEditClick = { toppingId ->
                    navController.navigate("${DestinasiEdit.route}/$toppingId")
                },
                onHistoryClick = { // <--- INI YANG TADI ERROR
                    navController.navigate(DestinasiRiwayat.route)
                }
            )
        }

        // 7. Rute Riwayat Transaksi (BARU)
        composable(route = DestinasiRiwayat.route) {
            HalamanRiwayat(
                onNavigateUp = { navController.popBackStack() }
            )
        }

        // 8. Rute Entry (Tambah Menu)
        composable(route = DestinasiEntry.route) {
            HalamanEntry(
                onNavigateUp = { navController.popBackStack() }
            )
        }

        // 9. Rute Edit (Edit Menu)
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEdit.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            HalamanEdit(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.popBackStack() }
            )
        }
    }
}