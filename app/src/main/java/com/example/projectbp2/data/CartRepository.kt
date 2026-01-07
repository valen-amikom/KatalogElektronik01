package com.example.projectbp2.data

// Fitur keranjang dan file ini dinonaktifkan sesuai permintaan untuk menyederhanakan aplikasi menjadi katalog.

/*
import android.app.Application
import com.example.projectbp2.data.dao.CartDao
import com.example.projectbp2.data.entity.CartEntity
import kotlinx.coroutines.flow.Flow

class CartRepository(application: Application) {

    private val cartDao: CartDao

    init {
        val db = AppDatabase.getDatabase(application)
        cartDao = db.cartDao()
    }

    fun getCartItems(): Flow<List<CartEntity>> {
        return cartDao.getAllCartItems()
    }

    suspend fun addToCart(item: CartEntity) {
        cartDao.insertItem(item)
    }

    suspend fun deleteFromCart(item: CartEntity) {
        cartDao.deleteItem(item)
    }
}
*/
