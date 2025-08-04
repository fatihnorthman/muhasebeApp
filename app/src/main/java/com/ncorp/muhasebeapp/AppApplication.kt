package com.ncorp.muhasebeapp

import android.app.Application
import androidx.room.Room
import com.ncorp.muhasebeapp.data.database.AppDatabase
import com.ncorp.muhasebeapp.repository.TransactionRepository

// Bu sınıf, uygulama ilk çalıştığında Room veritabanını başlatmak için kullanılır.
// Tüm uygulama boyunca Repository ve Database örneğine buradan ulaşabiliriz.

class AppApplication : Application() {

	// Geçici olarak lateinit tanımladık. App başlarken initialize edeceğiz.
	lateinit var database: AppDatabase
	lateinit var repository: TransactionRepository

	override fun onCreate() {
		super.onCreate()

		// Veritabanını oluşturuyoruz (Room veritabanı inşa edilir).
		database = Room.databaseBuilder(
			applicationContext,
			AppDatabase::class.java,
			"transaction_database"
		).build()

		// Veritabanındaki DAO'yu repository'e veriyoruz.
		repository = TransactionRepository(database.transactionDao())
	}
}
