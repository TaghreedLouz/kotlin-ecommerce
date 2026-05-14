package com.example.fainal_compose_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    navController:     NavController,
    viewModel: ProductModel
) {
    val cartItems  = viewModel.cartItems

    val totalPrice = cartItems.sumOf { item ->
        val price = item.price?.replace("$", "")?.toDoubleOrNull() ?: 0.0
        val qty   = item.qty ?: 1
        price * qty
    }

    var showSuccessSheet by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Cart(${cartItems.size})", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFFF5F5F5)
                )
            )
        },
        bottomBar = { BottomNavBar(navController, cartCount = cartItems.size) }
    ) { padding ->

        if (cartItems.isEmpty()) {
            Box(
                modifier         = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Image(
                        painter            = painterResource(R.drawable.ic_felled_cart),
                        contentDescription = "Empty Cart",
                        modifier           = Modifier.size(80.dp)
                    )
                    Text(
                        text       = "No orders yet",
                        fontSize   = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color      = Color.Gray
                    )
                    Text(
                        text      = "Add products and they'll appear here",
                        fontSize  = 14.sp,
                        color     = Color.LightGray,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
                    .padding(padding)
            ) {
                LazyVerticalGrid(
                    columns               = GridCells.Fixed(2),
                    modifier              = Modifier
                        .weight(1f)
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement   = Arrangement.spacedBy(10.dp)
                ) {
                    itemsIndexed(
                        items = cartItems,
                        key   = { index, _ -> index }
                    ) { _, item ->
                        CartItemCard(
                            item       = item,
                            onClick    = {
                                viewModel.selectedItem = item
                                navController.navigate(
                                    Screen.ProductDetails.createRoute(item.imageRes, item.name)
                                )
                            },
                            onRemove   = { viewModel.removeFromCart(item) },
                            onDecrease = { viewModel.decreaseQty(item) },
                            onIncrease = { viewModel.increaseQty(item) }
                        )
                    }
                }

                CartBottomSection(
                    totalPrice = totalPrice,
                    onBuyNow   = { showSuccessSheet = true }
                )
            }
        }
    }

    if (showSuccessSheet) {
        BuySuccessSheet(
            totalPrice = totalPrice,
            itemCount  = cartItems.size,
            onDismiss  = {
                showSuccessSheet = false
                viewModel.placeOrder()
                navController.navigate(Screen.Home.route) {
                    popUpTo(Screen.Home.route) { inclusive = true }
                }
            }
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BuySuccessSheet(
    totalPrice: Double,
    itemCount:  Int,
    onDismiss:  () -> Unit
) {

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor   = Color.White,
        shape            = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        dragHandle       = null,
    ) {
        Column(
            modifier            = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Box(
                modifier         = Modifier
                    .size(90.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF4CAF50)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector        = Icons.Default.Check,
                    contentDescription = null,
                    tint               = Color.White,
                    modifier           = Modifier.size(50.dp)
                )
            }

            Spacer(Modifier.height(4.dp))

            Text(
                text       = "Order Placed!",
                fontSize   = 22.sp,
                fontWeight = FontWeight.Bold,
                color      = Color(0xFF1A1A1A)
            )

            Text(
                text       = "Your order of $itemCount ${if (itemCount == 1) "item" else "items"} has been placed successfully.\nWe'll notify you when it's on the way!",
                fontSize   = 14.sp,
                color      = Color.Gray,
                textAlign  = TextAlign.Center,
                lineHeight = 22.sp
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFF5F5F5))
                    .padding(horizontal = 20.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Text("Total Paid", fontSize = 14.sp, color = Color.Gray)
                Text(
                    text       = "$${"%.2f".format(totalPrice)}",
                    fontSize   = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color      = Color(0xFF4CAF50)
                )
            }

            Spacer(Modifier.height(4.dp))

            Button(
                onClick  = onDismiss,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape  = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFAD2629))
            ) {
                Text("Back to Home", fontSize = 16.sp, color = Color.White)
            }
        }
    }
}


@Composable
private fun CartItemCard(
    item:       Item,
    onClick:    () -> Unit = {},
    onRemove:   () -> Unit,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Card(
        shape     = RoundedCornerShape(12.dp),
        colors    = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier  = Modifier
            .fillMaxWidth()
            .padding(5.dp)
            .clickable { onClick() }
    ) {
        Column {
            CartItemImg(imageRes = item.imageRes, onRemove = onRemove)
            CartItemInfo(
                name       = item.name,
                price      = item.price,
                quantity   = item.qty ?: 1,
                onDecrease = onDecrease,
                onIncrease = onIncrease
            )
        }
    }
}

@Composable
private fun CartItemImg(imageRes: Int, onRemove: () -> Unit) {
    Box {
        Image(
            painter            = painterResource(imageRes),
            contentDescription = null,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier.fillMaxWidth()
        )
        Icon(
            imageVector        = Icons.Default.Close,
            contentDescription = "Remove",
            tint               = Color.Red,
            modifier           = Modifier
                .align(Alignment.TopEnd)
                .padding(6.dp)
                .size(30.dp)
                .clip(CircleShape)
                .background(Color.White)
                .clickable { onRemove() }
        )
    }
}

@Composable
private fun CartItemInfo(
    name:       String,
    price:      String?,
    quantity:   Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Column(modifier = Modifier.padding(8.dp)) {

        Text(name, maxLines = 1, overflow = TextOverflow.Ellipsis)

        Spacer(Modifier.height(8.dp))

        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                price ?: "",
                color      = Color(0xFFAD2629),
                fontWeight = FontWeight.Bold
            )
            QuantitySelector(
                quantity   = quantity,
                onDecrease = onDecrease,
                onIncrease = onIncrease
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            "Buy now",
            color      = Color(0xFFAD2629),
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun CartBottomSection(
    totalPrice: Double,
    onBuyNow:   () -> Unit
) {
    Column(modifier = Modifier.padding(16.dp)) {

        HorizontalDivider()

        Spacer(Modifier.height(10.dp))

        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("SubTotal")
            Text("$${"%.2f".format(totalPrice)}", fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(12.dp))

        Button(
            onClick  = onBuyNow,
            modifier = Modifier.fillMaxWidth(),
            colors   = ButtonDefaults.buttonColors(Color(0xFFAD2629))
        ) {
            Text("Buy now")
        }
    }
}