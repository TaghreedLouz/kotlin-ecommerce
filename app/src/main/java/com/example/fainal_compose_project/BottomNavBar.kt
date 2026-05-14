package com.example.fainal_compose_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState

private val navItems = listOf(
    Triple(Screen.Home,       R.drawable.ic_home,       R.drawable.ic_felled_home),
    Triple(Screen.Categories, R.drawable.ic_categories, R.drawable.ic_felled_categories),
    Triple(Screen.Cart,       R.drawable.ic_cart,       R.drawable.ic_felled_cart),
    Triple(Screen.Favorite,   R.drawable.ic_favorite,   R.drawable.ic_felled_fav),
    Triple(Screen.Account,    R.drawable.ic_account,    R.drawable.ic_felled_account),
)

@Composable
fun BottomNavBar(
    navController: NavController,
    cartCount:     Int = 0
) {
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(Color(0xFFF6F6F6)),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment     = Alignment.CenterVertically
    ) {
        navItems.forEach { (screen, outlinedIcon, filledIcon) ->
            BottomNavBarItem(
                screen       = screen,
                outlinedIcon = outlinedIcon,
                filledIcon   = filledIcon,
                isSelected   = currentRoute == screen.route,
                cartCount    = cartCount,
                onItemClick  = {
                    if (currentRoute != screen.route) {
                        navController.navigate(screen.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState    = true
                        }
                    }
                }
            )
        }
    }
}

@Composable
private fun BottomNavBarItem(
    screen:       Screen,
    outlinedIcon: Int,
    filledIcon:   Int,
    isSelected:   Boolean,
    cartCount:    Int,
    onItemClick:  () -> Unit
) {
    Box(
        modifier         = Modifier.size(48.dp).clickable { onItemClick() },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter            = painterResource(if (isSelected) filledIcon else outlinedIcon),
            contentDescription = screen.route,
            modifier           = Modifier.size(if (isSelected) 24.dp else 22.dp),
            colorFilter        = ColorFilter.tint(
                if (isSelected) Color(0xFF8B1A1A) else Color.Gray
            )
        )
        if (screen == Screen.Cart && cartCount > 0 && !isSelected) {
            CartNotify(count = cartCount, modifier = Modifier.align(Alignment.TopEnd))
        }
    }
}

@Composable
private fun CartNotify(count: Int, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .size(20.dp)
            .clip(CircleShape)
            .background(Color.Red),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text       = if (count > 9) "9+" else "$count",
            color      = Color.White,
            fontSize   = 12.sp,
            fontWeight = FontWeight.Bold
        )
    }
}