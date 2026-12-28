package k4ustu3h.quickbite.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import k4ustu3h.quickbite.data.model.CheckoutPrefs
import k4ustu3h.quickbite.data.model.Order
import k4ustu3h.quickbite.data.model.OrderItem
import k4ustu3h.quickbite.data.model.PaymentMethod
import k4ustu3h.quickbite.data.repository.CheckoutPrefsRepository
import k4ustu3h.quickbite.data.repository.OrdersRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class OrdersViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = OrdersRepository(application)

    private val checkoutPrefsRepository = CheckoutPrefsRepository(application.applicationContext)

    val checkoutPrefs: StateFlow<CheckoutPrefs> = checkoutPrefsRepository.checkoutPrefs.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        CheckoutPrefs(),
    )

    val orders: StateFlow<List<Order>> = repository.orders.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList(),
    )

    private val _latestOrder = MutableStateFlow<Order?>(null)
    val latestOrder: StateFlow<Order?> = _latestOrder.asStateFlow()

    fun placeOrder(
        cartUiState: CartUiState,
        deliveryAddress: String,
        paymentMethod: PaymentMethod,
    ): Order? {
        val restaurantId = cartUiState.restaurantId ?: return null
        val restaurantName = cartUiState.restaurantName ?: return null
        if (cartUiState.isEmpty) return null

        val order = Order(
            id = "QB-${(1000..9999).random()}",
            restaurantId = restaurantId,
            restaurantName = restaurantName,
            items = cartUiState.items.map { cartItem ->
                OrderItem(
                    dishId = cartItem.dish.id,
                    name = cartItem.dish.name,
                    pricePaise = cartItem.dish.pricePaise,
                    isVeg = cartItem.dish.isVeg,
                    quantity = cartItem.quantity,
                )
            },
            itemTotalPaise = cartUiState.itemTotalPaise,
            deliveryFeePaise = cartUiState.deliveryFeePaise,
            grandTotalPaise = cartUiState.grandTotalPaise,
            deliveryAddress = deliveryAddress.trim(),
            paymentMethod = paymentMethod,
            placedAtMillis = System.currentTimeMillis(),
        )

        _latestOrder.value = order
        viewModelScope.launch {
            repository.saveOrder(order)
            checkoutPrefsRepository.save(deliveryAddress, paymentMethod)
        }
        return order
    }
}
