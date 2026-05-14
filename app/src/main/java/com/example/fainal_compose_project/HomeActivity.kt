package com.example.fainal_compose_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController:     NavController,
    viewModel: ProductModel = viewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title   = { Text("Good morning", fontWeight = FontWeight.Bold) },
                actions = {
                    SearchIconButton()
                    NotificationIconButton()
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF6F6F6))
            )
        },
        bottomBar = { BottomNavBar(navController, cartCount = viewModel.cartCount) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
        ) {
            item {
                HomeBannerSection(
                    onShopClick = {
                        val firstProduct = sampleProducts.first()
                        viewModel.selectedItem = firstProduct
                        navController.navigate(
                            Screen.ProductDetails.createRoute(firstProduct.imageRes, firstProduct.name)
                        )
                    }
                )
            }
            item {
                HomeProductsGrid(
                    navController     = navController,
                    viewModel = viewModel
                )
            }
        }
    }
}

@Composable
fun NotificationIconButton(onClick: () -> Unit = {}) {
    IconButton(onClick = onClick) {
        Box {
            Image(
                painter            = painterResource(R.drawable.notification),
                contentDescription = "Notification",
                modifier           = Modifier.size(24.dp)
            )
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(Color.Red)
                    .align(Alignment.TopEnd)
            )
        }
    }
}

@Composable
private fun HomeBannerSection(onShopClick: () -> Unit) {
    Spacer(Modifier.height(20.dp))
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
    ) {
        Image(
            painter            = painterResource(R.drawable.home_img),
            contentDescription = "Banner",
            contentScale       = ContentScale.Crop,
            modifier           = Modifier.fillMaxSize()
        )
        Column(modifier = Modifier.padding(16.dp)) {
            Text("lipsticks set", fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text("$10", color = Color.Red, fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Spacer(Modifier.height(6.dp))
            Button(
                onClick        = onShopClick,
                colors         = ButtonDefaults.buttonColors(containerColor = Color(0xffAD2629)),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp),
                shape          = RoundedCornerShape(4.dp),
                modifier       = Modifier.size(width = 100.dp, height = 50.dp)
            ) {
                Text("Shop Now", fontSize = 16.sp, fontWeight = FontWeight.Normal)
            }
        }
    }
}

@Composable
private fun HomeProductsGrid(
    navController:     NavController,
    viewModel: ProductModel
) {
    Column(modifier = Modifier.padding(horizontal = 12.dp)) {
        sampleProducts.chunked(2).forEach { row ->
            Spacer(Modifier.height(20.dp))
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                row.forEach { item ->
                    ProductCard(
                        item        = item,
                        isFav       = viewModel.isFavorite(item),
                        onFavToggle = { viewModel.toggleFavorite(item) },
                        onClick     = {
                            viewModel.selectedItem = item
                            navController.navigate(
                                Screen.ProductDetails.createRoute(item.imageRes, item.name)
                            )
                        },
                        modifier    = Modifier.weight(1f),
                        imageHeight = 130
                    )
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
        Spacer(Modifier.height(10.dp))
    }
}