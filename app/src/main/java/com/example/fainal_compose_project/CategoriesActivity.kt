package com.example.fainal_compose_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.navigation.NavController


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
    navController:     NavController,
    viewModel: ProductModel
) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title   = { Text("Categories", fontWeight = FontWeight.Bold) },
                actions = { SearchIconButton() },
                colors  = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = Color(0xFFF5F5F5)
                )
            )
        },
        bottomBar = { BottomNavBar(navController, cartCount = viewModel.cartCount) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .padding(padding)
        ) {
            CategoryGrid(
                categories      = sampleCategories,
                onCategoryClick = { item ->
                    navController.navigate(Screen.CategoryList.createRoute(item.name))
                }
            )
        }
    }
}

@Composable
private fun CategoryGrid(
    categories:      List<Item>,
    onCategoryClick: (Item) -> Unit = {}
) {
    LazyVerticalGrid(
        columns               = GridCells.Fixed(2),
        modifier              = Modifier.padding(12.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalArrangement   = Arrangement.spacedBy(10.dp)
    ) {
        items(categories) { category ->
            CategoryItem(item = category, onClick = { onCategoryClick(category) })
        }
    }
}

@Composable
private fun CategoryItem(
    item:    Item,
    onClick: () -> Unit = {}
) {
    Box(
        modifier = Modifier
            .height(160.dp)
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
    ) {
        Image(
            painter            = painterResource(item.imageRes),
            contentDescription = item.name,
            contentScale       = ContentScale.Crop,
            modifier           = Modifier.fillMaxSize()
        )
        Text(
            text       = item.name,
            color      = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize   = 14.sp,
            modifier   = Modifier
                .align(Alignment.BottomCenter)
                .padding(8.dp)
        )
    }
}