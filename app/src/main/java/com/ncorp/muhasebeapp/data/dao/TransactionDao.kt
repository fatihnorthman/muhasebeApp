package com.ncorp.muhasebeapp.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.ncorp.muhasebeapp.data.model.Account
import com.ncorp.muhasebeapp.data.model.Category
import com.ncorp.muhasebeapp.data.model.Transaction

// ===========================================
// DAO İNTERFACE'LERİ (VERİTABANI ERİŞİM KATMANI)
// ===========================================

// TransactionDao - İşlemler için veritabanı işlemleri
@Dao
interface TransactionDao {

	// Tüm işlemleri getir (en yeniden eskiye doğru sıralı)
	@Query("SELECT * FROM transactions ORDER BY date DESC")
	suspend fun getAllTransactions(): List<Transaction>

	// Belirli bir tarih aralığındaki işlemleri getir
	@Query("SELECT * FROM transactions WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
	suspend fun getTransactionsByDateRange(startDate: Long, endDate: Long): List<Transaction>

	// Gelir işlemlerini getir
	@Query("SELECT * FROM transactions WHERE type = 'GELIR' ORDER BY date DESC")
	suspend fun getIncomes(): List<Transaction>

	// Gider işlemlerini getir
	@Query("SELECT * FROM transactions WHERE type = 'GİDER' ORDER BY date DESC")
	suspend fun getExpenses(): List<Transaction>

	// Toplam gelir hesapla
	@Query("SELECT SUM(amount) FROM transactions WHERE type = 'GELIR'")
	suspend fun getTotalIncome(): Double?

	// Toplam gider hesapla
	@Query("SELECT SUM(amount) FROM transactions WHERE type = 'GİDER'")
	suspend fun getTotalExpense(): Double?

	// Yeni işlem ekle
	@Insert
	suspend fun insertTransaction(transaction: Transaction): Long

	// İşlem güncelle
	@Update
	suspend fun updateTransaction(transaction: Transaction)

	// İşlem sil
	@Delete
	suspend fun deleteTransaction(transaction: Transaction)

	// ID'ye göre işlem getir
	@Query("SELECT * FROM transactions WHERE id = :id")
	suspend fun getTransactionById(id: Long): Transaction?
}