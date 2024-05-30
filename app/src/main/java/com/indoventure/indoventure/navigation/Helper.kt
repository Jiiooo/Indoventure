package com.indoventure.indoventure.navigation

fun String?.shouldShowBottomBar(): Boolean {
    return this in setOf(
        Screen.Beranda.route,
        Screen.Akun.route,
        Screen.Suka.route,
        Screen.Tambah.route,
        Screen.Disimpan.route
    )
}