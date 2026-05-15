package com.hastashilpa.app.utils

import com.hastashilpa.app.R
import com.hastashilpa.app.models.Product
import com.hastashilpa.app.models.MarketplaceProduct

object SampleData {

    fun getProducts(): List<Product> {
        return listOf(
            Product(
                id = 1,
                name = "Bamboo Laptop Stand",
                description = "Modern ergonomic laptop stand made from premium bamboo poles. Perfect for home office use.",
                imageRes = R.drawable.img_laptop_stand,
                width = "30 cm",
                height = "15 cm",
                bambooPoles = "4 poles",
                caneQuantity = "2 meters",
                difficulty = "Medium",
                materialsRequired = "Bamboo poles, Cane strips, Sandpaper, Wood glue, Varnish"
            ),
            Product(
                id = 2,
                name = "Modern Lamp Shade",
                description = "Elegant bamboo lamp shade with intricate cane weaving. Gives warm ambient lighting.",
                imageRes = R.drawable.img_lamp_shade,
                width = "25 cm",
                height = "30 cm",
                bambooPoles = "6 poles",
                caneQuantity = "5 meters",
                difficulty = "Hard",
                materialsRequired = "Thin bamboo strips, Cane, Wire frame, Thread"
            ),
            Product(
                id = 3,
                name = "Bamboo Chair",
                description = "Strong and durable bamboo chair with comfortable cane seat weaving.",
                imageRes = R.drawable.img_bamboo_chair,
                width = "45 cm",
                height = "80 cm",
                bambooPoles = "12 poles",
                caneQuantity = "8 meters",
                difficulty = "Hard",
                materialsRequired = "Thick bamboo poles, Cane, Rope, Wood screws"
            ),
            Product(
                id = 4,
                name = "Bamboo Basket Organizer",
                description = "Stylish desk organizer basket woven from cane. Great for storing stationery.",
                imageRes = R.drawable.img_basket_organizer,
                width = "20 cm",
                height = "12 cm",
                bambooPoles = "2 poles",
                caneQuantity = "3 meters",
                difficulty = "Easy",
                materialsRequired = "Cane strips, Bamboo base, Dye"
            ),
            Product(
                id = 5,
                name = "Bamboo Phone Holder",
                description = "Compact and modern phone stand made from bamboo. Suitable for all phone sizes.",
                imageRes = R.drawable.img_phone_holder,
                width = "10 cm",
                height = "8 cm",
                bambooPoles = "2 poles",
                caneQuantity = "1 meter",
                difficulty = "Easy",
                materialsRequired = "Bamboo poles, Sandpaper, Varnish"
            )
        )
    }

    fun getMarketplaceProducts(): List<MarketplaceProduct> {
        return listOf(
            MarketplaceProduct(1, "Bamboo Laptop Stand", "₹ 850", R.drawable.img_laptop_stand, "Office"),
            MarketplaceProduct(2, "Modern Lamp Shade", "₹ 1200", R.drawable.img_lamp_shade, "Decor"),
            MarketplaceProduct(3, "Bamboo Chair", "₹ 3500", R.drawable.img_bamboo_chair, "Furniture"),
            MarketplaceProduct(4, "Basket Organizer", "₹ 450", R.drawable.img_basket_organizer, "Storage"),
            MarketplaceProduct(5, "Phone Holder", "₹ 350", R.drawable.img_phone_holder, "Accessories"),
            MarketplaceProduct(6, "Bamboo Tray Set", "₹ 650", R.drawable.img_bamboo_tray, "Kitchen")
        )
    }
}