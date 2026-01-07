package com.example.projectbp2.data

import android.app.Application
import com.example.projectbp2.data.dao.ProductDao
import com.example.projectbp2.data.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

class ProductRepository(application: Application) {

    private val productDao: ProductDao

    init {
        val db = AppDatabase.getDatabase(application)
        productDao = db.productDao()
    }

    fun getAllProducts(): Flow<List<ProductEntity>> {
        return productDao.getAllProducts()
    }

    fun searchProducts(query: String): Flow<List<ProductEntity>> {
        return productDao.searchProducts(query)
    }

    suspend fun insertAll(products: List<ProductEntity>) {
        productDao.insertAll(products)
    }

    suspend fun updateProduct(product: ProductEntity) {
        productDao.updateProduct(product)
    }
}
