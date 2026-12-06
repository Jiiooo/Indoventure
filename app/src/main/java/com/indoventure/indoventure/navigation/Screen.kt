package com.indoventure.indoventure.navigation

import com.indoventure.indoventure.data.Category

sealed class Screen(val route: String) {
    data object Welcome : Screen("welcome")
    data object Login : Screen("login")
    data object SignUp : Screen("signup")
    data object Home : Screen("home")
    data object Favorites : Screen("favorites")
    data object Add : Screen("add")
    data object Profile : Screen("profile")
    data object EditProfile : Screen("profile/edit")
    data object Chat : Screen("chat")

    data object CategoryList : Screen("category/{category}") {
        fun routeFor(category: Category) = "category/${category.name}"
    }

    data object Detail : Screen("detail/{id}") {
        fun routeFor(id: Int) = "detail/$id"
    }
}
