package com.ncorp.muhasebeapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ncorp.muhasebeapp.repository.TransactionRepository

// ViewModel'i oluştururken parametre (Repository) vermek için kullanılır.
// Android sisteminin ViewModel'ı nasıl yaratacağını buradan kontrol ederiz.

class TransactionViewModelFactory(
	private val repository: TransactionRepository
) : ViewModelProvider.Factory {

	// ViewModel sınıfı talep edildiğinde onu bu fonksiyon üzerinden oluştururuz.
	override fun <T : ViewModel> create(modelClass: Class<T>): T {
		if (modelClass.isAssignableFrom(TransactionViewModel::class.java)) {
			return TransactionViewModel(repository) as T
		}
		throw IllegalArgumentException("Unknown ViewModel class")
	}
}
