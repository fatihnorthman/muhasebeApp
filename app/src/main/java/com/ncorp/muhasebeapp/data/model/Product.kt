package com.ncorp.muhasebeapp.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// 5. PRODUCT ENTİTY (ÜRÜN TABLOSU)
// Stok takibi için ürün bilgilerini tutar
@Entity(tableName = "products")
data class Product(
	@PrimaryKey(autoGenerate = true)
	val id: Long = 0,

	val name: String, // Ürün adı

	val code: String? = null, // Ürün kodu/barkod

	@ColumnInfo(name = "purchase_price")
	val purchasePrice: Double, // Alış fiyatı

	@ColumnInfo(name = "sale_price")
	val salePrice: Double, // Satış fiyatı

	@ColumnInfo(name = "stock_quantity")
	val stockQuantity: Int, // Mevcut stok adedi

	@ColumnInfo(name = "min_stock_level")
	val minStockLevel: Int, // Minimum stok seviyesi

	@ColumnInfo(name = "category_id")
	val categoryId: Long, // Ürün kategorisi

	val unit: String = "Adet", // Birim (Adet, Kg, Litre vb.)

	@ColumnInfo(name = "is_active")
	val isActive: Boolean = true
)