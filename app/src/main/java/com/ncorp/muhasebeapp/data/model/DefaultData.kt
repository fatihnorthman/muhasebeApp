package com.ncorp.muhasebeapp.data.model

// ===========================================
// BAŞLANGIÇ VERİLERİ (DEFAULT DATA)
// ===========================================

// Uygulama ilk açıldığında varsayılan kategoriler oluşturmak için
object DefaultData {

	// Varsayılan gelir kategorileri
	val incomeCategories = listOf(
		Category(name = "Maaş", type = "GELIR", color = "#4CAF50", icon = "ic_work"),
		Category(name = "Satış", type = "GELIR", color = "#2196F3", icon = "ic_sell"),
		Category(name = "Kira Geliri", type = "GELIR", color = "#FF9800", icon = "ic_home"),
		Category(name = "Diğer", type = "GELIR", color = "#9C27B0", icon = "ic_more")
	)

	// Varsayılan gider kategorileri
	val expenseCategories = listOf(
		Category(name = "Yemek", type = "GİDER", color = "#F44336", icon = "ic_restaurant"),
		Category(name = "Ulaşım", type = "GİDER", color = "#FF5722", icon = "ic_directions_bus"),
		Category(name = "Kira", type = "GİDER", color = "#795548", icon = "ic_home"),
		Category(name = "Faturalar", type = "GİDER", color = "#607D8B", icon = "ic_receipt"),
		Category(name = "Alışveriş", type = "GİDER", color = "#E91E63", icon = "ic_shopping_cart"),
		Category(name = "Sağlık", type = "GİDER", color = "#009688", icon = "ic_local_hospital"),
		Category(name = "Eğlence", type = "GİDER", color = "#673AB7", icon = "ic_movie"),
		Category(name = "Diğer", type = "GİDER", color = "#9E9E9E", icon = "ic_more")
	)

	// Varsayılan hesaplar
	val defaultAccounts = listOf(
		Account(name = "Nakit", type = "NAKİT", currentBalance = 0.0),
		Account(name = "Banka Hesabı", type = "BANKA", currentBalance = 0.0),
		Account(name = "Kredi Kartı", type = "KREDİ_KARTI", currentBalance = 0.0)
	)
}