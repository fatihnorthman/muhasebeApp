package com.ncorp.muhasebeapp.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ncorp.muhasebeapp.data.dao.TransactionDao
import com.ncorp.muhasebeapp.data.model.Transaction

// Room veritabanı sınıfı. Uygulama açıldığında bu sınıf üzerinden veritabanına ulaşılır.
// @Database anotasyonu ile bu veritabanının:
// 1. Hangi tabloları içereceğini (entities)
// 2. Hangi sürümde olduğunu (version)
// 3. Şema dışa aktarılacak mı (exportSchema = false) belirtiyoruz.

@Database(
	entities = [Transaction::class], // Bu veritabanı sadece Transaction tablosunu içeriyor.
	version = 1,
	exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

	// Bu fonksiyon, veritabanı içindeki DAO (veri erişim nesnesi) arayüzüne ulaşmak için kullanılır.
	abstract fun transactionDao(): TransactionDao
}
