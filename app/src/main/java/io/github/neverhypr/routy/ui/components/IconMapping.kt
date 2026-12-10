package io.github.neverhypr.routy.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material.icons.automirrored.rounded.List
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Apps
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Block
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ChevronLeft
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ConfirmationNumber
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.DesktopWindows
import androidx.compose.material.icons.rounded.Directions
import androidx.compose.material.icons.automirrored.rounded.DirectionsBike
import androidx.compose.material.icons.rounded.DirectionsBus
import androidx.compose.material.icons.rounded.DirectionsCar
import androidx.compose.material.icons.rounded.DirectionsTransit
import androidx.compose.material.icons.automirrored.rounded.DirectionsWalk
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.automirrored.rounded.Help
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.LocalTaxi
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.automirrored.rounded.Logout
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.MyLocation
import androidx.compose.material.icons.rounded.NearMe
import androidx.compose.material.icons.rounded.NorthWest
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.Route
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.SwapHoriz
import androidx.compose.material.icons.rounded.SwapVert
import androidx.compose.material.icons.rounded.TwoWheeler
import androidx.compose.ui.graphics.vector.ImageVector

fun iconForName(name: String): ImageVector = when (name) {
    "location_on", "pin" -> Icons.Rounded.LocationOn
    "directions_bus", "bus" -> Icons.Rounded.DirectionsBus
    "local_taxi" -> Icons.Rounded.LocalTaxi
    "two_wheeler" -> Icons.Rounded.TwoWheeler
    "directions_car", "car" -> Icons.Rounded.DirectionsCar
    "schedule", "clock" -> Icons.Rounded.Schedule
    "near_me" -> Icons.Rounded.NearMe
    "block" -> Icons.Rounded.Block
    "my_location", "locate" -> Icons.Rounded.MyLocation
    "notifications", "bell" -> Icons.Rounded.Notifications
    "home" -> Icons.Rounded.Home
    "dashboard" -> Icons.Rounded.Dashboard
    "explore", "compass" -> Icons.Rounded.Explore
    "history" -> Icons.Rounded.History
    "favorite", "heart" -> Icons.Rounded.Favorite
    "settings" -> Icons.Rounded.Settings
    "apps", "ticket" -> if (name == "ticket") Icons.Rounded.ConfirmationNumber else Icons.Rounded.Apps
    "map" -> Icons.Rounded.Map
    "route" -> Icons.Rounded.Route
    "add", "plus" -> Icons.Rounded.Add
    "remove", "minus" -> Icons.Rounded.Remove
    "swap_vert" -> Icons.Rounded.SwapVert
    "swap" -> Icons.Rounded.SwapHoriz
    "directions" -> Icons.Rounded.Directions
    "arrow_forward", "arrow" -> Icons.AutoMirrored.Rounded.ArrowForward
    "arrow_up" -> Icons.Rounded.KeyboardArrowUp
    "close" -> Icons.Rounded.Close
    "check" -> Icons.Rounded.Check
    "info" -> Icons.Rounded.Info
    "auto_awesome", "spark" -> Icons.Rounded.AutoAwesome
    "payments" -> Icons.Rounded.Payments
    "group" -> Icons.Rounded.Group
    "person", "walk" -> if (name == "walk") Icons.AutoMirrored.Rounded.DirectionsWalk else Icons.Rounded.Person
    "light_mode", "sun" -> Icons.Rounded.LightMode
    "dark_mode", "moon" -> Icons.Rounded.DarkMode
    "desktop_windows", "monitor" -> Icons.Rounded.DesktopWindows
    "local_florist" -> Icons.Rounded.LocalFlorist
    "search" -> Icons.Rounded.Search
    "north_west" -> Icons.Rounded.NorthWest
    "metro" -> Icons.Rounded.DirectionsTransit
    "bike" -> Icons.AutoMirrored.Rounded.DirectionsBike
    "leaf" -> Icons.Rounded.Eco
    "logout" -> Icons.AutoMirrored.Rounded.Logout
    "help" -> Icons.AutoMirrored.Rounded.Help
    "external" -> Icons.AutoMirrored.Rounded.OpenInNew
    "chevron" -> Icons.Rounded.ChevronLeft
    "trending_up" -> Icons.AutoMirrored.Rounded.TrendingUp
    "list" -> Icons.AutoMirrored.Rounded.List
    else -> Icons.Rounded.DirectionsBus
}
