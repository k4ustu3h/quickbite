package k4ustu3h.quickbite.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import k4ustu3h.quickbite.data.model.CartItem
import k4ustu3h.quickbite.data.model.Dish
import k4ustu3h.quickbite.data.model.Order
import k4ustu3h.quickbite.data.model.PendingRestaurantSwitch
import k4ustu3h.quickbite.data.model.PersistedCart
import k4ustu3h.quickbite.data.model.ReorderResult
import k4ustu3h.quickbite.data.model.Restaurant
import k4ustu3h.quickbite.data.repository.CartRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {
    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState.asStateFlow()

    private val repository = CartRepository(application.applicationContext)
    private var hasUserMutated = false

    init {
        viewModelScope.launch {
            val saved = repository.loadCart()
            if (!hasUserMutated && saved.items.isNotEmpty()) {
                _uiState.value = CartUiState(
                    saved.restaurantId,
                    saved.restaurantName,
                    saved.items,
                )
            }
        }
    }

    private fun persistCurrentCart() {
        hasUserMutated = true
        val snapshot = _uiState.value
        viewModelScope.launch {
            repository.saveCart(
                PersistedCart(
                    snapshot.restaurantId,
                    snapshot.restaurantName,
                    snapshot.items,
                ),
            )
        }
    }

    fun addDish(restaurant: Restaurant, dish: Dish) {
        _uiState.update { state ->
            if (state.items.isNotEmpty() && state.restaurantId != restaurant.id) {
                return@update state.copy(
                    pendingSwitch = PendingRestaurantSwitch(
                        newRestaurant = restaurant,
                        dish = dish,
                    ),
                )
            }
            val existing = state.items.find { it.dish.id == dish.id }
            val updatedItems = if (existing != null) {
                state.items.map { item ->
                    if (item.dish.id == dish.id) {
                        item.copy(quantity = (item.quantity + 1).coerceAtMost(CartUiState.MAX_ITEM_QUANTITY))
                    } else {
                        item
                    }
                }
            } else {
                state.items + CartItem(dish = dish, quantity = 1)
            }
            state.copy(
                restaurantId = restaurant.id,
                restaurantName = restaurant.name,
                items = updatedItems,
                pendingSwitch = null,
            )
        }
        persistCurrentCart()
    }

    fun incrementDish(dishId: String): Int {
        var updatedQuantity = 0
        _uiState.update { state ->
            state.copy(
                items = state.items.map { item ->
                    if (item.dish.id == dishId) {
                        val next = (item.quantity + 1).coerceAtMost(CartUiState.MAX_ITEM_QUANTITY)
                        updatedQuantity = next
                        item.copy(quantity = next)
                    } else {
                        item
                    }
                },
            )
        }
        persistCurrentCart()
        return updatedQuantity
    }

    fun decrementDish(dishId: String) {
        _uiState.update { state ->
            val updatedItems = state.items.mapNotNull { item ->
                when {
                    item.dish.id != dishId -> item
                    item.quantity > 1 -> item.copy(quantity = item.quantity - 1)
                    else -> null
                }
            }

            if (updatedItems.isEmpty()) {
                CartUiState()
            } else {
                state.copy(items = updatedItems)
            }
        }
        persistCurrentCart()
    }

    fun confirmRestaurantSwitch() {
        _uiState.update { state ->
            val pending = state.pendingSwitch ?: return@update state
            CartUiState(
                restaurantId = pending.newRestaurant.id,
                restaurantName = pending.newRestaurant.name,
                items = listOf(CartItem(dish = pending.dish, quantity = 1)),
            )
        }
        persistCurrentCart()
    }

    fun dismissRestaurantSwitch() {
        _uiState.update { state ->
            state.copy(pendingSwitch = null)
        }
    }

    fun clearCart() {
        _uiState.value = CartUiState()
        persistCurrentCart()
    }

    fun restoreCart(snapshot: CartUiState) {
        if (snapshot.isEmpty) return
        _uiState.value = CartUiState(
            snapshot.restaurantId,
            snapshot.restaurantName,
            snapshot.items,
        )
        persistCurrentCart()
    }

    fun reorder(restaurant: Restaurant, order: Order): ReorderResult {
        val dishesById = restaurant.dishes.associateBy { it.id }
        val restoredItems = order.items.mapNotNull { orderItem ->
            val dish = dishesById[orderItem.dishId] ?: return@mapNotNull null
            CartItem(dish, orderItem.quantity.coerceIn(1, CartUiState.MAX_ITEM_QUANTITY))
        }

        val missingCount = order.items.size - restoredItems.size
        if (restoredItems.isEmpty()) {
            return ReorderResult(0, missingCount)
        }

        _uiState.value = CartUiState(
            restaurant.id,
            restaurant.name,
            restoredItems,
        )
        persistCurrentCart()

        return ReorderResult(
            restoredItems.size,
            missingCount,
        )
    }
}
