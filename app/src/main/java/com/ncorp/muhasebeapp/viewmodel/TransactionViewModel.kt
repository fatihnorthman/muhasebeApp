package com.ncorp.muhasebeapp.viewmodel

import androidx.lifecycle.*
import com.ncorp.muhasebeapp.data.model.Transaction
import com.ncorp.muhasebeapp.repository.TransactionRepository
import kotlinx.coroutines.launch

// ViewModel sınıfı, UI (Fragment) ile Repository arasındaki bağlantıyı sağlar.
// Lifecycle'a duyarlıdır, yani ekran döndüğünde veri kaybı yaşamazsın.
// ViewModel, veri çekme ve güncelleme işlemlerini View'dan (Fragment) ayırır.

class TransactionViewModel(
	private val repository: TransactionRepository
) : ViewModel() {

	// Tüm işlemleri LiveData olarak alıyoruz.
	val allTransactions: LiveData<List<Transaction>> = repository.allTransactions

	// Toplam gelir ve gider verileri
	val totalIncome: LiveData<Double?> = repository.totalIncome
	val totalExpense: LiveData<Double?> = repository.totalExpense

	// Yeni işlem eklemek için coroutine başlatılır.
	fun insert(transaction: Transaction) = viewModelScope.launch {
		repository.insert(transaction)
	}

	// Var olan işlemi güncellemek için coroutine başlatılır.
	fun update(transaction: Transaction) = viewModelScope.launch {
		repository.update(transaction)
	}

	// İşlemi silmek için coroutine başlatılır.
	fun delete(transaction: Transaction) = viewModelScope.launch {
		repository.delete(transaction)
	}
}
