package com.example.fainal_compose_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoriteScreen(
    navController:     NavController,
    viewModel: ProductModel
) {
    val favorites = viewModel.favorites

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title   = { Text("Favorite", fontWeight = FontWeight.Bold) },
                actions = { SearchIconButton() },
                colors  = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFFF5F5F5)
                )
            )
        },
        bottomBar = { BottomNavBar(navController, cartCount = viewModel.cartCount) }
    ) { padding ->

        if (favorites.isEmpty()) {
            EmptyFavoriteMessage(modifier = Modifier.padding(padding))
        } else {
            LazyVerticalGrid(
                columns               = GridCells.Fixed(2),
                modifier              = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(Color.White)
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement   = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(
                    items = favorites,
                    key   = { index, _ -> index }
                ) { _, item ->
                    ProductCard(
                        item        = item,
                        isFav       = true,
                        onFavToggle = { viewModel.toggleFavorite(item) },
                        onClick     = {
                            viewModel.selectedItem = item
                            navController.navigate(
                                Screen.ProductDetails.createRoute(item.imageRes, item.name)
                            )
                        },
                        imageHeight = 150
                    )
                }
            }
        }
    }
}

@Composable
private fun EmptyFavoriteMessage(modifier: Modifier = Modifier) {
    Box(
        modifier         = modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Image(
                painter            = painterResource(R.drawable.ic_felled_fav),
                contentDescription = "Empty Favorite",
                modifier           = Modifier.size(80.dp)
            )
            Text(
                text       = "No favorites yet",
                fontSize   = 18.sp,
                fontWeight = FontWeight.Bold,
                color      = Color.Gray
            )
            Text(
                text      = "Tap the heart icon on any product\nto add it here",
                fontSize  = 14.sp,
                color     = Color.LightGray,
                textAlign = TextAlign.Center
            )
        }
    }
}