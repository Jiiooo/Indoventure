package com.indoventure.indoventure.navigation

sealed class Screen (val route: String){
    data object App : Screen("App")
    data object Beranda : Screen("Beranda")
    data object Suka: Screen("Suka")
    data object Tambah: Screen("Tambah")
    data object Disimpan: Screen("Disimpan")
    data object DetailDisimpan: Screen("Detail_Disimpan")
    data object Akun: Screen("Akun")
    data object Detail:Screen("Detail")
    data object Budaya:Screen("Budaya")
    data object First:Screen("First")
    data object LoginScreen:Screen("Login")
    data object SignUpScreen:Screen("SignUp")
    data object Mall:Screen("Mall")
    data object Restoran:Screen("Restoran")
    data object Gym:Screen("Gym")
    data object THiburan:Screen("THiburan")
    data object Pantai:Screen("Pantai")
    data object Hotel:Screen("Hotel")
    data object Religi:Screen("Religi")
    data object Alam:Screen("Alam")
}