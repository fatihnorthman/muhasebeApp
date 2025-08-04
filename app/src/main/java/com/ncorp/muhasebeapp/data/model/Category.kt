package com.ncorp.muhasebeapp.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// 2. CATEGORY ENTİTY (KATEGORİ TABLOSU)
// Gelir/gider kategorilerini tutar (yemek, ulaşım, maaş vb.)
@Entity(tableName = "categories")
data class Category(
	@PrimaryKey(autoGenerate = true)
	val id: Long = 0,

	val name: String, // Kategori adı (örn: "Yemek", "Ulaşım")

	val type: String, // "GELIR" veya "GİDER"

	val color: String, // Renk kodu (örn: "#FF5722")

	val icon: String, // Icon adı

	@ColumnInfo(name = "is_active")
	val isActive: Boolean = true // Aktif mi pasif mi?
)
