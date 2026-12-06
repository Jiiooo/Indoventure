package com.indoventure.indoventure.data

import androidx.compose.runtime.mutableStateListOf

/** Favorit disimpan di memori selama proses aplikasi hidup. */
object Favorites {
    private val ids = mutableStateListOf<Int>()

    operator fun contains(id: Int): Boolean = id in ids

    fun toggle(id: Int) {
        if (!ids.remove(id)) ids.add(id)
    }

    fun all(): List<Destination> = ids.mapNotNull(DestinationData::byId)
}
