package com.ncorp.muhasebeapp.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

// Bu veri sınıfı (data class), her bir gelir veya gider işlemini temsil eder.
// Room kütüphanesi bu sınıfı tabloya dönüştürür ve işlemleri bu tablo üzerinden yapar.

// @Entity anotasyonu, bu sınıfın veritabanında bir tablo olacağını belirtir.
// tableName ile bu tablonun adını "transactions" olarak belirliyoruz.
@Entity(tableName = "transactions") // "transactions" adında tablo oluşturur
data class Transaction(
	@PrimaryKey(autoGenerate = true) // Otomatik artan ID (1,2,3,4...)
	val id: Long = 0,

	val type: String, // "GELIR" veya "GİDER" yazısı

	@ColumnInfo(name = "amount") // Veritabanında "amount" sütunu olacak
	val amount: Double, // Para miktarı (örn: 1500.50)

	@ColumnInfo(name = "category_id")
	val categoryId: Long, // Hangi kategoriye ait (yemek, ulaşım vb.)

	@ColumnInfo(name = "account_id")
	val accountId: Long, // Hangi hesaptan (nakit, banka vb.)

	val description: String, // Açıklama metni

	val date: Long, // Tarih (milisaniye cinsinden)

	@ColumnInfo(name = "customer_id")
	val customerId: Long? = null // Müşteri ID'si (opsiyonel)
)