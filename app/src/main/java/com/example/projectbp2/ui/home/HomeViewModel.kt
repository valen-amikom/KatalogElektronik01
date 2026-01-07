package com.example.projectbp2.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.projectbp2.data.ProductRepository
import com.example.projectbp2.data.entity.ProductEntity
import kotlinx.coroutines.launch

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ProductRepository = ProductRepository(application)

    val products: LiveData<List<ProductEntity>> = repository.getAllProducts().asLiveData()

    fun searchProducts(query: String): LiveData<List<ProductEntity>> {
        return repository.searchProducts(query).asLiveData()
    }

    fun updateProduct(product: ProductEntity) {
        viewModelScope.launch {
            repository.updateProduct(product)
        }
    }

    init {
        // Initial data seeding
        viewModelScope.launch {
            if (repository.getAllProducts().asLiveData().value.isNullOrEmpty()){
                val initialProducts = listOf(
                    ProductEntity(name = "Kulkas 1 Pintu", price = 2000000, imageUrl = "", description = "Kulkas 1 pintu dengan teknologi terkini.", unit = 10),
                    ProductEntity(name = "Fan Cooler", price = 3000000, imageUrl = "", description = "Pendingin ruangan yang sejuk dan hemat energi.", unit = 5),
                    ProductEntity(name = "Television Slim", price = 4000000, imageUrl = "", description = "Televisi dengan layar jernih dan desain tipis.", unit = 8)
                )
                repository.insertAll(initialProducts)
            }
        }
    }
}
