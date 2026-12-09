package com.bignerdranch.android.zd5_1.data

data class Product(
    val id: Int,
    val title: String,
    val description: String,
    val price: String,
    val rating: Double,
    val category: String,
    val seller: String,
    val inStock: Boolean
)

val ProductsList = listOf(
    Product(
        id = 1,
        title = "Беспроводные наушники SoundPro X2",
        description = "Полноразмерные Bluetooth-наушники с активным шумоподавлением, автономностью до 40 часов и поддержкой быстрой зарядки через USB-C.",
        price = "6 490 ₽",
        rating = 4.9,
        category = "Электроника и аудио",
        seller = "TechStore Official",
        inStock = true
    ),
    Product(
        id = 2,
        title = "Умные часы FitTrack Active 4",
        description = "Спортивные смарт-часы с AMOLED-экраном, измерением пульса, уровня кислорода в крови, GPS-модулем и защитой от воды 5 ATM.",
        price = "4 990 ₽",
        rating = 4.7,
        category = "Гаджеты",
        seller = "SmartWorld",
        inStock = true
    ),
    Product(
        id = 3,
        title = "Механическая клавиатура KeyMaster RGB",
        description = "Компактная игровая клавиатура 75% на тихих линейных переключателях с настраиваемой подсветкой и съемным кабелем.",
        price = "5 290 ₽",
        rating = 4.8,
        category = "Компьютерная периферия",
        seller = "CyberGear",
        inStock = true
    ),
    Product(
        id = 4,
        title = "Кофеварка рожковая Barista Home",
        description = "Компактная кофеварка с давлением помпы 15 бар, встроенным капучинатором и подогревом чашек для приготовления эспрессо и капучино.",
        price = "11 990 ₽",
        rating = 4.6,
        category = "Бытовая техника",
        seller = "HomeComfort",
        inStock = false
    )
)