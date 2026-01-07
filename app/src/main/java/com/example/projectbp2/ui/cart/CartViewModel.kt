package com.example.projectbp2.ui.cart

// Fitur keranjang dan file ini dinonaktifkan sesuai permintaan untuk menyederhanakan aplikasi menjadi katalog.

/*
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.projectbp2.data.CartRepository
import com.example.projectbp2.data.entity.CartEntity
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: CartRepository = CartRepository(application)

    private val _addToCartResult = MutableLiveData<Boolean>()
    val addToCartResult: LiveData<Boolean> = _addToCartResult

    // Mengambil semua item dari keranjang (menggunakan Flow)
    val allCartItems: LiveData<List<CartEntity>> = repository.getCartItems().asLiveData()

    fun addToCart(product: CartEntity) {
        viewModelScope.launch {
            try {
                repository.addToCart(product)
                _addToCartResult.value = true
            } catch (e: Exception) {
                _addToCartResult.value = false
            }
        }
    }

    fun deleteFromCart(item: CartEntity) {
        viewModelScope.launch {
            repository.deleteFromCart(item)
        }
    }
}
*/
