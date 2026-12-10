package io.github.neverhypr.routy.model

val appConfig = AppConfig(
    appName = "Routy",
    profile = ProfileConfig(
        defaultName = "",
        namePlaceholder = "nombre"
    ),
    location = LocationConfig(
        neighborhood = "Bastión Popular",
        city = "Guayaquil",
        province = "Guayas",
        country = "Ecuador",
        shortLabel = "Bastión Popular",
        fullLabel = "Bastión Popular, Guayaquil, Guayas, Ecuador",
        originLabel = "Ubicación actual",
        coords = Coordinates(lat = -2.1045, lng = -79.9362)
    ),
    locale = "es-EC",
    currency = "USD",
    walkingMinutes = 3,
    initialSavedPlaceIds = listOf("place-1", "place-2")
)

val places = listOf(
    Place(
        id = "place-1",
        name = "Ubicación 1",
        block = "Bloque 1",
        icon = "location_on",
        color = "lavender",
        time = "Hace 2 horas",
        mapPoint = MapPoint(x = 24.0, y = 66.0),
        distanceKm = 2.8,
        address = "Bloque 1 · ${appConfig.location.fullLabel}"
    ),
    Place(
        id = "place-2",
        name = "Ubicación 2",
        block = "Bloque 2",
        icon = "location_on",
        color = "peach",
        time = "Ayer, 08:30",
        mapPoint = MapPoint(x = 46.0, y = 42.0),
        distanceKm = 4.1,
        address = "Bloque 2 · ${appConfig.location.fullLabel}"
    ),
    Place(
        id = "place-3",
        name = "Ubicación 3",
        block = "Bloque 3",
        icon = "location_on",
        color = "mint",
        time = "Lun, 17:45",
        mapPoint = MapPoint(x = 72.0, y = 34.0),
        distanceKm = 5.6,
        address = "Bloque 3 · ${appConfig.location.fullLabel}"
    ),
    Place(
        id = "place-4",
        name = "Ubicación 4",
        block = "Bloque 4",
        icon = "location_on",
        color = "blue",
        time = "Dom, 12:10",
        mapPoint = MapPoint(x = 64.0, y = 74.0),
        distanceKm = 3.4,
        address = "Bloque 4 · ${appConfig.location.fullLabel}"
    ),
    Place(
        id = "place-5",
        name = "Ubicación 5",
        block = "Bloque 5",
        icon = "location_on",
        color = "peach",
        time = "Sáb, 11:20",
        mapPoint = MapPoint(x = 82.0, y = 58.0),
        distanceKm = 6.9,
        address = "Bloque 5 · ${appConfig.location.fullLabel}"
    )
)

val routePresets = listOf(
    RoutePreset(
        id = "preset-center",
        label = "Centro",
        origin = "Bastión Popular",
        destination = "Centro",
        distanceKm = 11.4,
        originPoint = MapPoint(x = 22.0, y = 68.0),
        destinationPoint = MapPoint(x = 78.0, y = 28.0)
    ),
    RoutePreset(
        id = "preset-terminal",
        label = "Terminal Terrestre",
        origin = "Bastión Popular",
        destination = "Terminal Terrestre",
        distanceKm = 8.6,
        originPoint = MapPoint(x = 22.0, y = 68.0),
        destinationPoint = MapPoint(x = 70.0, y = 44.0),
        unavailableTransportIds = listOf("mototaxi")
    ),
    RoutePreset(
        id = "preset-place3",
        label = "Ubicación 3",
        origin = "Ubicación actual",
        destination = "Ubicación 3",
        distanceKm = 5.6,
        originPoint = MapPoint(x = 24.0, y = 66.0),
        destinationPoint = MapPoint(x = 72.0, y = 34.0)
    )
)

val transports = listOf(
    Transport(
        id = "bus",
        name = "Autobús",
        type = "Autobús",
        icon = "directions_bus",
        color = "lavender",
        label = "32 asientos",
        unavailableLabel = "Sin asientos",
        seatsCaption = "servicio urbano",
        description = "${places[0].name} → ${places[2].name}",
        destinationId = "place-3",
        time = "3 min",
        price = 0.35,
        basePrice = 0.35,
        perKmPrice = 0.03,
        minutesPerKm = 3.1,
        frequency = "Cada 8–10 min",
        duration = "24 min"
    ),
    Transport(
        id = "taxi",
        name = "Taxi",
        type = "Taxi",
        icon = "local_taxi",
        color = "peach",
        label = "4 plazas",
        unavailableLabel = "Sin plazas",
        seatsCaption = "viaja acompañado",
        description = "${appConfig.location.neighborhood} · Recogida cercana",
        destinationId = "place-2",
        time = "4 min",
        price = 3.0,
        basePrice = 1.5,
        perKmPrice = 0.45,
        minutesPerKm = 2.1,
        frequency = "6 taxis disponibles",
        duration = "18 min"
    ),
    Transport(
        id = "mototaxi",
        name = "Mototaxi",
        type = "Mototaxi",
        icon = "two_wheeler",
        color = "mint",
        label = "1 plaza",
        unavailableLabel = "Sin plazas",
        seatsCaption = "casco incluido",
        description = "${appConfig.location.neighborhood} · Casco incluido",
        destinationId = "place-4",
        time = "2 min",
        price = 1.0,
        basePrice = 0.75,
        perKmPrice = 0.25,
        minutesPerKm = 1.8,
        frequency = "8 mototaxis disponibles",
        duration = "14 min"
    ),
    Transport(
        id = "car",
        name = "Coche compartido",
        type = "Coche",
        icon = "directions_car",
        color = "blue",
        label = "4 plazas",
        unavailableLabel = "Sin plazas",
        seatsCaption = "viaje compartido",
        description = "${appConfig.location.neighborhood} · 4 plazas",
        destinationId = "place-5",
        time = "A 280 m",
        price = 4.0,
        basePrice = 1.8,
        perKmPrice = 0.42,
        minutesPerKm = 1.9,
        frequency = "3 coches disponibles",
        duration = "12 min"
    )
)

val notifications = listOf(
    NotificationItem(
        icon = transports[0].icon,
        title = "Tu ruta, a tiempo",
        text = "${transports[0].name}: servicio simulado disponible en ${appConfig.location.neighborhood}.",
        time = "Hace 10 minutos · Demo"
    ),
    NotificationItem(
        icon = "explore",
        title = "Mapa listo en Explorar",
        text = "Especifica un origen y destino en Explorar para comparar tarifas por tipo de transporte.",
        time = "Hace 25 minutos · Demo"
    )
)

val transportModes = listOf(TransportMode(name = "Todos", icon = "apps")) +
    transports.map { transport ->
        TransportMode(name = transport.type, icon = transport.icon)
    }

val departureOptions = listOf("Ahora", "En 15 min", "En 30 min", "En 1 hora")
