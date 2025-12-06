package com.vipuljha.jpcnav3.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed class Route : NavKey {

    @Serializable
    data object Home : Route()

    @Serializable
    data class Detail(val id: Int) : Route()

    @Serializable
    data object Error : Route()
}