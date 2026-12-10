package io.github.neverhypr.routy.model

enum class Page(
    val route: String,
    val label: String
) {
    INICIO("inicio", "Inicio"),
    EXPLORAR("explorar", "Explorar"),
    HISTORIAL("historial", "Historial"),
    GUARDADOS("guardados", "Guardados")
}

enum class AppSheet(
    val key: String,
    val title: String
) {
    SETTINGS("settings", "Ajustes"),
    ROUTE("route", "Tu próximo trayecto"),
    NOTIFICATIONS("notifications", "Tu día, al día.")
}
