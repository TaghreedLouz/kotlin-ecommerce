package com.example.fainal_compose_project

data class Item(
    val imageRes: Int,
    val name: String,
    val oldPrice: String? = null,
    val newPrice: String? = null,
    val discount: String? = null,
    val sold: String? = null,
    val price: String? = null,
    val qty: Int? = null,
    val brand: String? = null,
)

val sampleCategories = listOf(
    Item(imageRes = R.drawable.categories_img1, name = "Skin creams"),
    Item(imageRes = R.drawable.categories_img2, name = "Nail products"),
    Item(imageRes = R.drawable.categories_img3, name = "Perfume"),
    Item(imageRes = R.drawable.categories_img4, name = "Skin care Tools"),
    Item(imageRes = R.drawable.categories_img5, name = "Makeup"),
    Item(imageRes = R.drawable.categories_img6, name = "Hair care tools"),
    Item(imageRes = R.drawable.categories_img7, name = "Hair care tools"),
    Item(imageRes = R.drawable.categories_img8, name = "Hair care tools"),
)

val categoryProducts: Map<String, List<Item>> = mapOf(

    "Skin creams" to listOf(
        Item(R.drawable.home_img1, "Skin Cream SPF 50",  oldPrice = "$20", newPrice = "$15", sold = "120 sold", brand = "Qmele"),
        Item(R.drawable.home_img2, "Night Repair Cream", oldPrice = "$30", newPrice = "$22", sold = "80 sold",  brand = "Qmele"),
        Item(R.drawable.home_img3, "Vitamin C Cream",    oldPrice = "$25", newPrice = "$18", discount = "%28", sold = "60 sold", brand = "Qmele"),
        Item(R.drawable.home_img4, "Moisturizing Cream", oldPrice = "$18", newPrice = "$12", sold = "200 sold", brand = "Qmele"),
        Item(R.drawable.home_img1, "Anti-Aging Cream",   oldPrice = "$35", newPrice = "$28", discount = "%20", sold = "45 sold", brand = "Qmele"),
        Item(R.drawable.home_img2, "Whitening Cream",    oldPrice = "$22", newPrice = "$16", sold = "90 sold",  brand = "Qmele"),
    ),

    "Nail products" to listOf(
        Item(R.drawable.home_img3, "Nail Polish Red",   oldPrice = "$10", newPrice = "$7",  sold = "300 sold", brand = "Qmele"),
        Item(R.drawable.home_img4, "Nail Polish Pink",  oldPrice = "$10", newPrice = "$7",  sold = "250 sold", brand = "Qmele"),
        Item(R.drawable.home_img1, "Nail Strengthener", oldPrice = "$15", newPrice = "$11", discount = "%27", sold = "100 sold", brand = "Qmele"),
        Item(R.drawable.home_img2, "Nail Remover",      oldPrice = "$8",  newPrice = "$5",  sold = "180 sold", brand = "Qmele"),
        Item(R.drawable.home_img3, "Nail Art Kit",      oldPrice = "$20", newPrice = "$14", sold = "75 sold",  brand = "Qmele"),
        Item(R.drawable.home_img4, "Gel Nail Polish",   oldPrice = "$18", newPrice = "$13", discount = "%28", sold = "130 sold", brand = "Qmele"),
    ),

    "Perfume" to listOf(
        Item(R.drawable.home_img1, "Rose Perfume 50ml", oldPrice = "$45", newPrice = "$35", sold = "60 sold",  brand = "Qmele"),
        Item(R.drawable.home_img2, "Oud Perfume 100ml", oldPrice = "$60", newPrice = "$48", discount = "%20", sold = "40 sold", brand = "Qmele"),
        Item(R.drawable.home_img3, "Floral Mist",       oldPrice = "$30", newPrice = "$22", sold = "110 sold", brand = "Qmele"),
        Item(R.drawable.home_img4, "Fresh Cologne",     oldPrice = "$35", newPrice = "$25", sold = "85 sold",  brand = "Qmele"),
        Item(R.drawable.home_img1, "Vanilla Scent",     oldPrice = "$40", newPrice = "$30", discount = "%25", sold = "55 sold", brand = "Qmele"),
        Item(R.drawable.home_img2, "Citrus Burst",      oldPrice = "$28", newPrice = "$20", sold = "95 sold",  brand = "Qmele"),
    ),

    "Skin care Tools" to listOf(
        Item(R.drawable.home_img3, "Facial Roller",      oldPrice = "$25", newPrice = "$18", sold = "140 sold", brand = "Qmele"),
        Item(R.drawable.home_img4, "Gua Sha Stone",      oldPrice = "$20", newPrice = "$14", sold = "110 sold", brand = "Qmele"),
        Item(R.drawable.home_img1, "Face Massager",      oldPrice = "$35", newPrice = "$26", discount = "%26", sold = "70 sold", brand = "Qmele"),
        Item(R.drawable.home_img2, "Pore Cleanser",      oldPrice = "$30", newPrice = "$22", sold = "90 sold",  brand = "Qmele"),
        Item(R.drawable.home_img3, "LED Face Mask",      oldPrice = "$50", newPrice = "$38", discount = "%24", sold = "35 sold", brand = "Qmele"),
        Item(R.drawable.home_img4, "Microneedle Roller", oldPrice = "$22", newPrice = "$15", sold = "60 sold",  brand = "Qmele"),
    ),

    "Makeup" to listOf(
        Item(R.drawable.home_img1, "Foundation SPF 30", oldPrice = "$28", newPrice = "$20", sold = "200 sold", brand = "Qmele"),
        Item(R.drawable.home_img2, "Lipstick Set",      oldPrice = "$22", newPrice = "$15", discount = "%32", sold = "160 sold", brand = "Qmele"),
        Item(R.drawable.home_img3, "Eyeshadow Palette", oldPrice = "$35", newPrice = "$25", sold = "120 sold", brand = "Qmele"),
        Item(R.drawable.home_img4, "Mascara Volume",    oldPrice = "$18", newPrice = "$12", sold = "250 sold", brand = "Qmele"),
        Item(R.drawable.home_img1, "Blush Palette",     oldPrice = "$20", newPrice = "$14", discount = "%30", sold = "90 sold",  brand = "Qmele"),
        Item(R.drawable.home_img2, "Concealer Stick",   oldPrice = "$15", newPrice = "$10", sold = "180 sold", brand = "Qmele"),
    ),

    "Hair care tools" to listOf(
        Item(R.drawable.home_img3, "Hair Dryer Pro",        oldPrice = "$40", newPrice = "$30", sold = "75 sold",  brand = "Qmele"),
        Item(R.drawable.home_img4, "Straightener Ceramic",  oldPrice = "$50", newPrice = "$38", discount = "%24", sold = "55 sold", brand = "Qmele"),
        Item(R.drawable.home_img1, "Curling Iron",          oldPrice = "$35", newPrice = "$26", sold = "65 sold",  brand = "Qmele"),
        Item(R.drawable.home_img2, "Hair Brush Set",        oldPrice = "$20", newPrice = "$14", sold = "130 sold", brand = "Qmele"),
        Item(R.drawable.home_img3, "Scalp Massager",        oldPrice = "$15", newPrice = "$10", discount = "%33", sold = "200 sold", brand = "Qmele"),
        Item(R.drawable.home_img4, "Hair Clips Set",        oldPrice = "$12", newPrice = "$8",  sold = "300 sold", brand = "Qmele"),
    ),
)

val sampleProducts = listOf(
    Item(R.drawable.home_img1, "Device Laser Hair Rem...", oldPrice = "$25", newPrice = "$18", sold = "10 sold"),
    Item(R.drawable.home_img2, "Device Laser Hair Rem...", oldPrice = "$15", newPrice = "$10", sold = "50 sold"),
    Item(R.drawable.home_img3, "Device Laser Hair Rem...", oldPrice = "$25", newPrice = "$18", discount = "%50", sold = "30 sold"),
    Item(R.drawable.home_img4, "Device Laser Hair Rem...", oldPrice = "$15", newPrice = "$10", discount = "%33", sold = "20 sold"),
)