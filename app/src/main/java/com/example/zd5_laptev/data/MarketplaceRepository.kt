package com.example.zd5_laptev.data

//статический репозиторий маркетплейсов
object MarketplaceRepository {

    val marketplaces: List<Marketplace> = listOf(
        Marketplace(
            id = 1,
            title = "Wildberries",
            description = "Большой выбор одежды, обуви, товаров для дома и техники с доставкой в пункты выдачи.",
            category = "Универсальный",
            deliverySpeed = "1–3 дня",
            rating = "4.8 ★",
            commission = "от 5%",
            supportPhone = "+78001007505"
        ),
        Marketplace(
            id = 2,
            title = "Ozon",
            description = "Площадка с быстрой доставкой, рассрочкой и товарами на каждый день.",
            category = "Универсальный",
            deliverySpeed = "От 1 дня",
            rating = "4.9 ★",
            commission = "от 4%",
            supportPhone = "+78002347000"
        ),
        Marketplace(
            id = 3,
            title = "Яндекс Маркет",
            description = "Магазин техники и товаров для дома с быстрой доставкой и оплатой частями.",
            category = "Электроника и дом",
            deliverySpeed = "От 1 часа",
            rating = "4.7 ★",
            commission = "от 5%",
            supportPhone = "+78002509639"
        ),
        Marketplace(
            id = 4,
            title = "Мегамаркет",
            description = "Маркетплейс техники, продуктов и товаров для дома с кешбэком.",
            category = "Техника и продукты",
            deliverySpeed = "1–4 дня",
            rating = "4.6 ★",
            commission = "от 3%",
            supportPhone = "+78006000888"
        ),
        Marketplace(
            id = 5,
            title = "Lamoda",
            description = "Магазин одежды, обуви и аксессуаров с примеркой перед покупкой.",
            category = "Одежда и обувь",
            deliverySpeed = "1–2 дня",
            rating = "4.8 ★",
            commission = "от 15%",
            supportPhone = "+78003332359"
        ),
        Marketplace(
            id = 6,
            title = "AliExpress",
            description = "Товары из-за рубежа и от местных продавцов по низким ценам.",
            category = "Гаджеты и товары",
            deliverySpeed = "3–14 дней",
            rating = "4.5 ★",
            commission = "от 5%",
            supportPhone = "+78007079090"
        )
    )

    //поиск маркетплейса по id
    fun getMarketplaceById(id: Int): Marketplace? {
        return marketplaces.find { it.id == id }
    }
}
