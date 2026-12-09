package com.example.zd5_laptev.data

//статический репозиторий маркетплейсов
object MarketplaceRepository {

    val marketplaces: List<Marketplace> = listOf(
        Marketplace(
            id = 1,
            title = "Wildberries",
            description = "Крупнейший онлайн-ритейлер с широким ассортиментом одежды, обуви, электроники и товаров для дома с развитой сетью пунктов выдачи.",
            category = "Универсальный",
            deliverySpeed = "1–3 дня",
            rating = "4.8 ★",
            commission = "от 5% до 25%",
            supportPhone = "+78001007505"
        ),
        Marketplace(
            id = 2,
            title = "Ozon",
            description = "Мультикатегорийный маркетплейс с быстрой логистикой, сервисами рассрочки, подпиской Premium и продажей товаров по всей стране.",
            category = "Универсальный",
            deliverySpeed = "От 1 дня",
            rating = "4.9 ★",
            commission = "от 4% до 22%",
            supportPhone = "+78002347000"
        ),
        Marketplace(
            id = 3,
            title = "Яндекс Маркет",
            description = "Торговая площадка с умным подбором товаров, интеграцией с Яндекс Пэй и Сплитом, а также доставкой по клику за 15–30 минут.",
            category = "Электроника и дом",
            deliverySpeed = "От 1 часа",
            rating = "4.7 ★",
            commission = "от 5% до 20%",
            supportPhone = "+78002509639"
        ),
        Marketplace(
            id = 4,
            title = "Мегамаркет",
            description = "Маркетплейс с крупным кешбэком бонусами Спасибо, электроникой, продуктами питания и товарами повседневного спроса.",
            category = "Техника и продукты",
            deliverySpeed = "1–4 дня",
            rating = "4.6 ★",
            commission = "от 3% до 18%",
            supportPhone = "+78006000888"
        ),
        Marketplace(
            id = 5,
            title = "Lamoda",
            description = "Специализированный маркетплейс оригинальной брендовой одежды, обуви, аксессуаров и косметики с примеркой перед покупкой.",
            category = "Одежда и обувь",
            deliverySpeed = "1–2 дня",
            rating = "4.8 ★",
            commission = "от 15% до 35%",
            supportPhone = "+78003332359"
        ),
        Marketplace(
            id = 6,
            title = "AliExpress",
            description = "Международная торговая площадка с товарами напрямую от зарубежных и российских поставщиков по доступным ценам.",
            category = "Гаджеты и товары из-за рубежа",
            deliverySpeed = "3–14 дней",
            rating = "4.5 ★",
            commission = "от 5% до 8%",
            supportPhone = "+78007079090"
        )
    )

    //поиск маркетплейса по id
    fun getMarketplaceById(id: Int): Marketplace? {
        return marketplaces.find { it.id == id }
    }
}
