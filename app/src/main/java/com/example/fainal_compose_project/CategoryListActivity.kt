package com.example.fainal_compose_project

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import java.net.URLDecoder


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryListScreen(
    navController:     NavController,
    viewModel: ProductModel = viewModel(),
    categoryName:      String
) {
    val decodedName = URLDecoder.decode(categoryName, "UTF-8")
    val products    = categoryProducts[decodedName] ?: emptyList()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = decodedName, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.KeyboardArrowLeft, contentDescription = "Back")
                    }
                },
                actions = { SearchIconButton() },
                colors  = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFF5F5F5))
            )
        },
    ) { padding ->

        if (products.isEmpty()) {
            Box(
                modifier         = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(Color.White),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text      = "No products in this category",
                    fontSize  = 16.sp,
                    color     = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }
        } else {
            LazyVerticalGrid(
                columns               = GridCells.Fixed(2),
                modifier              = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement   = Arrangement.spacedBy(12.dp)
            ) {
                items(
                    items = products,
                    key   = { it.name + it.imageRes }
                ) { item ->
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
                        imageHeight = 150
                    )
                }
            }
        }
    }
}