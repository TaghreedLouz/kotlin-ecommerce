package com.example.fainal_compose_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen(
    navController: NavController,
    viewModel: ProductModel,
    imageRes: Int,
    name: String
) {

    val currentItem = remember(imageRes, name) {
        viewModel.selectedItem ?: Item(
            imageRes = imageRes,
            name     = name,
            oldPrice = "$25",
            newPrice = "$10",
            brand    = "Qmele",
            sold     = "50 sold"
        )
    }

    val isFav = viewModel.isFavorite(currentItem)

    var quantity          by remember { mutableStateOf(1) }
    var lastAddedQuantity by remember { mutableStateOf(0) }

    val isAdded = quantity == lastAddedQuantity

    val displayPrice = currentItem.newPrice ?: currentItem.price ?: currentItem.oldPrice ?: "$10"

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        currentItem.name,
                        fontSize   = 16.sp,
                        fontWeight = FontWeight.Bold,
                        maxLines   = 1
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.KeyboardArrowLeft, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            ProductDetailsBottomBar(
                isAdded  = isAdded,
                onBuyNow = {
                    repeat(quantity) {
                        viewModel.addToCart(currentItem)
                    }
                    lastAddedQuantity = quantity
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
                .verticalScroll(rememberScrollState())
        ) {

            ProductDetailsImage(
                imageRes    = currentItem.imageRes,
                name        = currentItem.name,
                isFav       = isFav,
                onFavToggle = { viewModel.toggleFavorite(currentItem) }
            )

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {

                Spacer(Modifier.height(12.dp))

                ProductDetailsPriceRow(
                    price      = displayPrice,
                    quantity   = quantity,
                    onDecrease = { if (quantity > 1) quantity-- },
                    onIncrease = { quantity++ }
                )

                Spacer(Modifier.height(8.dp))

                ProductDetailsRatingRow()

                Spacer(Modifier.height(12.dp))
                Divider()
                Spacer(Modifier.height(12.dp))

                ProductDetailsDescription()

                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun ProductDetailsImage(
    imageRes:    Int,
    name:        String,
    isFav:       Boolean,
    onFavToggle: () -> Unit
) {
    Box(modifier = Modifier.fillMaxWidth()) {

        Image(
            painter            = painterResource(imageRes),
            contentDescription = name,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier
                .fillMaxWidth()
                .height(250.dp)
        )

        FavoriteButton(
            isFav    = isFav,
            onClick  = onFavToggle,
            modifier = Modifier.align(Alignment.TopEnd)
        )
    }
}

@Composable
private fun ProductDetailsPriceRow(
    price:      String,
    quantity:   Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Text(price, fontSize = 18.sp, fontWeight = FontWeight.Bold)

        QuantitySelector(
            quantity   = quantity,
            onDecrease = onDecrease,
            onIncrease = onIncrease
        )
    }
}

@Composable
private fun ProductDetailsRatingRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp)
            .border(1.dp, Color.LightGray, RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment     = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector        = Icons.Default.Star,
                contentDescription = "Star",
                tint               = Color(0xFFFFA500),
                modifier           = Modifier.size(16.dp)
            )
            Spacer(Modifier.width(4.dp))
            Text("4.8", fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.width(6.dp))
            Text("|  50 Orders", fontSize = 13.sp, color = Color.Gray, fontWeight = FontWeight.Bold)
        }

        Icon(
            Icons.Default.KeyboardArrowRight,
            contentDescription = "More",
            tint               = Color.Gray,
            modifier           = Modifier.size(25.dp)
        )
    }
}

@Composable
private fun ProductDetailsDescription() {
    Text(
        text = "1. Applicable: 100-240V working voltage, suitable for all the countries in the world.\n" +
                "2. Painless: Adjustable optimal energy level according to the skin tolerance. " +
                "Providing the gentle treatment painlessly and easily, without hurting the skin. " +
                "The LED light clear shows the energy level.\n" +
                "3. Fast and big treatment area: wavelength > 510um, 3cm², seat size not too big or neither too small.",
        fontSize   = 16.sp,
        color      = Color.Black,
        lineHeight = 36.sp
    )
}

@Composable
private fun ProductDetailsBottomBar(
    isAdded:  Boolean,
    onBuyNow: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .border(
                0.2.dp,
                Color.Gray,
                RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp)
            ),
        shape           = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
        shadowElevation = 12.dp,
        color           = Color.White
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment     = Alignment.CenterVertically
        ) {

            Image(
                painter            = painterResource(R.drawable.ic_add_cart),
                contentDescription = "Cart",
                modifier           = Modifier.size(24.dp),
                colorFilter        = ColorFilter.tint(if (isAdded) Color(0xFF4CAF50) else Color(0xFFAD2629))
            )

            Button(
                onClick  = onBuyNow,
                modifier = Modifier
                    .weight(1f)
                    .height(50.dp),
                shape  = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isAdded) Color(0xFF4CAF50) else Color(0xFFAD2629)
                )
            ) {
                Text(
                    text     = if (isAdded) "Added to Cart" else "Buy now",
                    fontSize = 16.sp
                )
            }
        }
    }
}