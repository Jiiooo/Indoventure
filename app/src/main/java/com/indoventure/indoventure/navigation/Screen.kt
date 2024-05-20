package com.indoventure.indoventure.navigation

sealed class Screen (val route: String){
    data object Beranda : Screen("Beranda")
    data object Suka: Screen("Suka")
    data object Tambah: Screen("Tambah")
    data object Disimpan: Screen("Disimpan")
    data object Akun: Screen("Akun")
    data object Detail:Screen("Detail")
    data object Budaya:Screen("Budaya")
}