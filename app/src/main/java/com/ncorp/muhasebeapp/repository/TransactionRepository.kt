package com.ncorp.muhasebeapp.repository

import com.ncorp.muhasebeapp.data.dao.TransactionDao
import com.ncorp.muhasebeapp.data.model.Transaction

// Repository, DAO ile ViewModel arasında bir köprü görevi görür.
// Veriyi doğrudan ViewModel içinde çağırmak yerine Repository üzerinden çağırmak
// daha temiz ve test edilebilir bir yapı oluşturur.

class TransactionRepository(
	private val dao: TransactionDao // DAO arayüzünü alarak içeri aktarıyoruz
) {

	// Tüm işlemleri canlı olarak getirir (LiveData)
	val allTransactions = dao.getAllTransactions()

	// Tüm gelirlerin toplamı
	val totalIncome = dao.getTotalIncome()

	// Tüm giderlerin toplamı
	val totalExpense = dao.getTotalExpense()

	// Yeni işlem ekler (suspend: Coroutine kullanımı ile çalışır)
	suspend fun insert(transaction: Transaction) = dao.insert(transaction)

	// Var olan işlemi günceller
	suspend fun update(transaction: Transaction) = dao.update(transaction)

	// İşlemi siler
	suspend fun delete(transaction: Transaction) = dao.delete(transaction)
}
