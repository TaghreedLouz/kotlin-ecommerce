package com.example.fainal_compose_project

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel


class ProductModel : ViewModel() {


    var selectedItem: Item? by mutableStateOf(null)
    private val _favorites = mutableStateListOf<Item>()
    val favorites: List<Item> get() = _favorites
    fun toggleFavorite(item: Item) {
        if (_favorites.contains(item)) _favorites.remove(item)
        else _favorites.add(item)
    }


    fun isFavorite(item: Item): Boolean = _favorites.contains(item)
    private val _cartItems = mutableStateListOf<Item>()
    val cartItems: List<Item> get() = _cartItems
    val cartCount: Int get() = _cartItems.size

    fun addToCart(item: Item) {
        val idx = _cartItems.indexOfFirst {
            it.imageRes == item.imageRes && it.name == item.name
        }

        if (idx >= 0) {
            val old = _cartItems[idx]
            _cartItems[idx] = old.copy(qty = (old.qty ?: 1) + 1)
        } else {
            _cartItems.add(
                item.copy(qty = 1, price = item.newPrice ?: item.price ?: "$10")
            )
        }
    }

    fun increaseQty(item: Item) {
        val idx = _cartItems.indexOf(item)
        if (idx >= 0) {
            _cartItems[idx] = item.copy(qty = (item.qty ?: 1) + 1)
        }
    }

    fun decreaseQty(item: Item) {
        val idx = _cartItems.indexOf(item)
        if (idx >= 0) {
            val currentQty = item.qty ?: 1
            if (currentQty <= 1) {
                _cartItems.removeAt(idx)
            } else {
                _cartItems[idx] = item.copy(qty = currentQty - 1)
            }
        }
    }

    fun removeFromCart(item: Item) {
        _cartItems.remove(item)
    }
    private val _orders = mutableStateListOf<Item>()
    val orders: List<Item> get() = _orders
    fun placeOrder() {
        _orders.addAll(_cartItems)
        _cartItems.clear()
    }

    fun removeFromOrders(item: Item) {
        _orders.remove(item)
    }
}