package com.example.coffeeapp.model

import com.example.coffeeapp.R

// image = full size (home/detail), thumbnail = compressed (cart/favorites)
// category matches the chips in HomeScreenCategory
val coffeeProducts = listOf(
    Product(
        id = 1,
        name = "Espresso",
        price = 350.0,
        description = "Rich and bold espresso with a smooth finish.",
        category = "Espresso",
        image = R.drawable.espresso,
        thumbnail = R.drawable.espresso_compressed
    ),
    Product(
        id = 2,
        name = "Americano",
        price = 400.0,
        description = "Espresso combined with hot water for a smooth, balanced taste.",
        category = "Americano",
        image = R.drawable.americano,
        thumbnail = R.drawable.americano_compressed
    ),
    Product(
        id = 3,
        name = "Cappuccino",
        price = 450.0,
        description = "A classic combination of espresso, steamed milk and silky foam.",
        category = "Cappuccino",
        image = R.drawable.cappuccino,
        thumbnail = R.drawable.cappuccino_compressed
    ),
    Product(
        id = 4,
        name = "Latte",
        price = 475.0,
        description = "Smooth espresso blended with creamy steamed milk.",
        category = "Latte",
        image = R.drawable.latte,
        thumbnail = R.drawable.latte_compressed
    ),
    Product(
        id = 5,
        name = "Mocha",
        price = 500.0,
        description = "Espresso, chocolate and steamed milk with a rich chocolate finish.",
        category = "Mocha",
        image = R.drawable.mocha,
        thumbnail = R.drawable.mocha_compressed
    ),
    Product(
        id = 6,
        name = "Flat White",
        price = 475.0,
        description = "Velvety steamed milk combined with rich espresso.",
        category = "Flat White",
        image = R.drawable.flat_white,
        thumbnail = R.drawable.flat_white_compressed
    ),
    Product(
        id = 7,
        name = "Ristretto",
        price = 375.0,
        description = "A concentrated espresso with an intense and smooth flavor.",
        category = "Ristretto",
        image = R.drawable.ristretto,
        thumbnail = R.drawable.ristretto_compressed
    ),
    Product(
        id = 8,
        name = "Caramel Latte",
        price = 525.0,
        description = "Creamy latte finished with a subtle caramel sweetness.",
        category = "Latte",
        image = R.drawable.caramel_latte,
        thumbnail = R.drawable.caramel_latte_compressed
    ),
    Product(
        id = 9,
        name = "Double Espresso",
        price = 425.0,
        description = "Two shots of bold espresso for a stronger kick.",
        category = "Espresso",
        image = R.drawable.espresso,
        thumbnail = R.drawable.espresso_compressed
    ),
    Product(
        id = 10,
        name = "Espresso Macchiato",
        price = 400.0,
        description = "Espresso marked with a small dollop of milk foam.",
        category = "Espresso",
        image = R.drawable.espresso,
        thumbnail = R.drawable.espresso_compressed
    ),
    Product(
        id = 11,
        name = "Long Black",
        price = 425.0,
        description = "Hot water topped with a double shot of espresso, keeping the crema.",
        category = "Americano",
        image = R.drawable.americano,
        thumbnail = R.drawable.americano_compressed
    ),
    Product(
        id = 12,
        name = "Iced Americano",
        price = 425.0,
        description = "Chilled espresso over ice and cold water, crisp and refreshing.",
        category = "Americano",
        image = R.drawable.americano,
        thumbnail = R.drawable.americano_compressed
    ),
    Product(
        id = 13,
        name = "Double Ristretto",
        price = 450.0,
        description = "Two short, concentrated shots with a sweet, intense body.",
        category = "Ristretto",
        image = R.drawable.ristretto,
        thumbnail = R.drawable.ristretto_compressed
    ),
    Product(
        id = 14,
        name = "Vanilla Latte",
        price = 500.0,
        description = "Smooth latte sweetened with a touch of vanilla.",
        category = "Latte",
        image = R.drawable.latte,
        thumbnail = R.drawable.latte_compressed
    ),
    Product(
        id = 15,
        name = "Hazelnut Latte",
        price = 525.0,
        description = "Creamy latte with a warm, nutty hazelnut flavor.",
        category = "Latte",
        image = R.drawable.caramel_latte,
        thumbnail = R.drawable.caramel_latte_compressed
    ),
    Product(
        id = 16,
        name = "Cinnamon Cappuccino",
        price = 475.0,
        description = "Classic cappuccino dusted with warming cinnamon.",
        category = "Cappuccino",
        image = R.drawable.cappuccino,
        thumbnail = R.drawable.cappuccino_compressed
    ),
    Product(
        id = 17,
        name = "Iced Cappuccino",
        price = 475.0,
        description = "Espresso, cold milk and airy foam served over ice.",
        category = "Cappuccino",
        image = R.drawable.cappuccino,
        thumbnail = R.drawable.cappuccino_compressed
    ),
    Product(
        id = 18,
        name = "Oat Flat White",
        price = 500.0,
        description = "Flat white made with creamy oat milk.",
        category = "Flat White",
        image = R.drawable.flat_white,
        thumbnail = R.drawable.flat_white_compressed
    ),
    Product(
        id = 19,
        name = "White Mocha",
        price = 525.0,
        description = "Espresso and steamed milk with sweet white chocolate.",
        category = "Mocha",
        image = R.drawable.mocha,
        thumbnail = R.drawable.mocha_compressed
    ),
    Product(
        id = 20,
        name = "Dark Chocolate Mocha",
        price = 550.0,
        description = "Espresso with steamed milk and deep dark chocolate.",
        category = "Mocha",
        image = R.drawable.mocha,
        thumbnail = R.drawable.mocha_compressed
    )
)
