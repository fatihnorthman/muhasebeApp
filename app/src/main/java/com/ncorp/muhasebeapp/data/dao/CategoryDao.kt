package com.ncorp.muhasebeapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.ncorp.muhasebeapp.data.model.Category

// CategoryDao - Kategoriler için veritabanı işlemleri
@Dao
interface CategoryDao {

	// Tüm kategorileri getir
	@Query("SELECT * FROM categories WHERE is_active = 1 ORDER BY name")
	suspend fun getAllCategories(): List<Category>

	// Gelir kategorilerini getir
	@Query("SELECT * FROM categories WHERE type = 'GELIR' AND is_active = 1 ORDER BY name")
	suspend fun getIncomeCategories(): List<Category>

	// Gider kategorilerini getir
	@Query("SELECT * FROM categories WHERE type = 'GİDER' AND is_active = 1 ORDER BY name")
	suspend fun getExpenseCategories(): List<Category>

	// Kategori ekle
	@Insert
	suspend fun insertCategory(category: Category): Long

	// Kategori güncelle
	@Update
	suspend fun updateCategory(category: Category)

	// Kategori sil (pasife çek)
	@Query("UPDATE categories SET is_active = 0 WHERE id = :id")
	suspend fun deactivateCategory(id: Long)

	// ID'ye göre kategori getir
	@Query("SELECT * FROM categories WHERE id = :id")
	suspend fun getCategoryById(id: Long): Category?
}
