package com.ncorp.muhasebeapp.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// 3. ACCOUNT ENTİTY (HESAP TABLOSU)
// Kasa, banka hesapları vb. para kaynaklarını tutar
@Entity(tableName = "accounts")
data class Account(
	@PrimaryKey(autoGenerate = true)
	val id: Long = 0,

	val name: String, // Hesap adı (örn: "Nakit", "Garanti Bankası")

	val type: String, // "NAKİT", "BANKA", "KREDİ_KARTI"

	@ColumnInfo(name = "current_balance")
	val currentBalance: Double, // Güncel bakiye

	@ColumnInfo(name = "account_number")
	val accountNumber: String? = null, // Hesap numarası (opsiyonel)

	val currency: String = "TL", // Para birimi

	@ColumnInfo(name = "is_active")
	val isActive: Boolean = true
)
