package com.example.fainal_compose_project

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


//  TopBar Shared Components
@Composable
fun SearchIconButton(onClick: () -> Unit = {}) {
    IconButton(onClick = onClick) {
        Image(
            painter            = painterResource(R.drawable.search),
            contentDescription = "Search",
            modifier           = Modifier.size(24.dp)
        )
    }
}


//  Favorite Button

@Composable
fun FavoriteButton(
    isFav:    Boolean,
    onClick:  () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .padding(top = 8.dp, end = 8.dp)
            .size(32.dp)
            .clip(CircleShape)
            .background(Color.White)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication        = null
            ) { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter            = painterResource(
                if (isFav) R.drawable.ic_felled_fav else R.drawable.ic_favorite
            ),
            contentDescription = if (isFav) "Remove from favorites" else "Add to favorites",
            modifier           = Modifier.size(18.dp),
            colorFilter        = ColorFilter.tint(
                if (isFav) Color(0xffAD2629) else Color.Black
            )
        )
    }
}


//  Quantity Selector

@Composable
fun QuantitySelector(
    quantity:   Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        QuantityButton(label = "−", color = Color(0xFFD59293), onClick = onDecrease)
        Text(
            text       = "0$quantity",
            modifier   = Modifier.padding(horizontal = 10.dp),
            fontSize   = 15.sp,
            fontWeight = FontWeight.Bold
        )
        QuantityButton(label = "+", color = Color(0xFFAD2629), onClick = onIncrease)
    }
}

@Composable
private fun QuantityButton(
    label:   String,
    color:   Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(26.dp)
            .clip(CircleShape)
            .background(color)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text       = label,
            color      = Color.White,
            fontSize   = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}


//  Product Card

@Composable
fun ProductCard(
    item:         Item,
    isFav:        Boolean,
    onFavToggle:  () -> Unit,
    onClick:      () -> Unit,
    modifier:     Modifier = Modifier,
    imageHeight:  Int      = 150,
    showBrand:    Boolean  = true,
    showSold:     Boolean  = true,
    showOldPrice: Boolean  = true,
) {
    Card(
        shape     = RoundedCornerShape(12.dp),
        colors    = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp),
        modifier  = modifier.clickable { onClick() }
    ) {
        Column {
            Box {
                Image(
                    painter            = painterResource(item.imageRes),
                    contentDescription = item.name,
                    contentScale       = ContentScale.Crop,
                    modifier           = Modifier
                        .fillMaxWidth()
                        .height(imageHeight.dp)
                )
                item.discount?.let { disc ->
                    Box(
                        modifier = Modifier
                            .padding(top = 10.dp, start = 10.dp)
                            .size(width = 46.dp, height = 26.dp)
                            .background(
                                color = Color(0xFFAD2629),
                                shape = RoundedCornerShape(6.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = disc, color = Color.White, fontSize = 12.sp)
                    }
                }
                FavoriteButton(
                    isFav    = isFav,
                    onClick  = onFavToggle,
                    modifier = Modifier.align(Alignment.TopEnd)
                )
            }
            Column(
                modifier            = Modifier.padding(vertical = 8.dp, horizontal = 12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text       = item.name,
                    fontSize   = 14.sp,
                    maxLines   = 1,
                    overflow   = TextOverflow.Ellipsis,
                    fontWeight = FontWeight.Medium
                )
                if (showBrand) {
                    Text(text = item.brand ?: "Qmele", fontSize = 13.sp, color = Color.Black)
                }
                Row(
                    modifier              = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment     = Alignment.CenterVertically
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        if (showOldPrice) {
                            item.oldPrice?.let {
                                Text(
                                    text           = it,
                                    fontSize       = 12.sp,
                                    color          = Color.Gray,
                                    textDecoration = TextDecoration.LineThrough
                                )
                            }
                        }
                        val priceToShow = item.newPrice ?: item.price ?: item.oldPrice ?: ""
                        Text(
                            text       = priceToShow,
                            fontSize   = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color      = Color(0xFFAD2629)
                        )
                    }
                    if (showSold) {
                        item.sold?.let {
                            Text(text = it, fontSize = 11.sp, color = Color.Gray)
                        }
                    }
                }
            }
        }
    }
}