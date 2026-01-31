package com.example.remedialucp2_074.view.uicontroller

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.remedialucp2_074.view.HomeScreen
import com.example.remedialucp2_074.view.KategoriScreen
import com.example.remedialucp2_074.view.route.DestinasiBuku
import com.example.remedialucp2_074.view.route.DestinasiEditKategori
import com.example.remedialucp2_074.view.route.DestinasiEntryKategori
import com.example.remedialucp2_074.view.route.DestinasiHome
import com.example.remedialucp2_074.view.route.DestinasiKategori

@Composable
fun BukuApp(navController: NavHostController = rememberNavController(),
              modifier: Modifier) {
    HostNavigasi(navController = navController)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HostNavigasi(
    navController: NavHostController,
    modifier: Modifier = Modifier
){
    NavHost(navController = navController,
        startDestination = DestinasiHome.route,
        modifier = Modifier) {
        composable(DestinasiHome.route){
            HomeScreen(
                navigateToKategori = {navController.navigate(DestinasiKategori.route)},
                navigateToBuku = {navController.navigate(DestinasiBuku.route)}
            )
        }
        composable(DestinasiKategori.route){
            KategoriScreen(
                navigateToTambahKategori = {navController.navigate(DestinasiEntryKategori.route)},
                navigateToEditKategori = {
                    navController.navigate("${DestinasiEditKategori.route}/${it}")
                }
            )
        }
        composable(DestinasiEntryKategori.route){
            EntryKategoriScreen(
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(
            route = DestinasiEditKategori.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEditKategori.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            EditKategoriScreen(
                navigateBack = { navController.popBackStack() },
                onNavigateUp = { navController.navigateUp() }
            )
        }
        composable(DestinasiBuku.route){
            BukuScreen(
                navigateToEditBuku = {
                    navController.navigate("${DestinasiEditBuku.route}/${it}")
                },
                navigateToTambahBuku = {
                    navController.navigate(DestinasiEntryBuku.route)
                }
            )
        }
        composable(DestinasiEntryBuku.route) {
            EntryBukuScreen(
                navigateBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(route = DestinasiEditBuku.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEditBuku.itemIdArg) {
                type = NavType.IntType
            })
        ) {
            EditBukuScreen(
                navigateBack = {
                    navController.popBackStack()
                },
                onNavigateUp = {
                    navController.navigateUp()
                }
            )
        }
    }
}