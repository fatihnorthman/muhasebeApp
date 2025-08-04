package com.ncorp.muhasebeapp.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// 4. CUSTOMER ENTİTY (MÜŞTERİ TABLOSU)
// Müşteri ve tedarikçi bilgilerini tutar
@Entity(tableName = "customers")
data class Customer(
	@PrimaryKey(autoGenerate = true)
	val id: Long = 0,

	val name: String, // Müşteri adı

	val phone: String? = null, // Telefon numarası

	val email: String? = null, // E-posta adresi

	val address: String? = null, // Adres bilgisi

	val type: String, // "MÜŞTERİ" veya "TEDARİKÇİ"

	@ColumnInfo(name = "total_debt")
	val totalDebt: Double = 0.0, // Toplam borç

	@ColumnInfo(name = "total_credit")
	val totalCredit: Double = 0.0, // Toplam alacak

	@ColumnInfo(name = "created_date")
	val createdDate: Long = System.currentTimeMillis()
)
