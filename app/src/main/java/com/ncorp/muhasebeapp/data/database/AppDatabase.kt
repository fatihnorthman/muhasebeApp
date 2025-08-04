package com.ncorp.muhasebeapp.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.ncorp.muhasebeapp.data.dao.AccountDao
import com.ncorp.muhasebeapp.data.dao.CategoryDao
import com.ncorp.muhasebeapp.data.dao.TransactionDao
import com.ncorp.muhasebeapp.data.model.Account
import com.ncorp.muhasebeapp.data.model.Category
import com.ncorp.muhasebeapp.data.model.Customer
import com.ncorp.muhasebeapp.data.model.Invoice
import com.ncorp.muhasebeapp.data.model.InvoiceItem
import com.ncorp.muhasebeapp.data.model.Product
import com.ncorp.muhasebeapp.data.model.Transaction
import com.ncorp.muhasebeapp.utils.Converters

// ===========================================
// VERİTABANI SINIFI (ROOM DATABASE)
// ===========================================

@Database(
	entities = [
		Transaction::class,
		Category::class,
		Account::class,
		Customer::class,
		Product::class,
		Invoice::class,
		InvoiceItem::class
	],
	version = 1, // Veritabanı versiyonu
	exportSchema = false // Şema export etme
)
@TypeConverters(Converters::class) // Tip dönüştürücüler
abstract class FinanceDatabase : RoomDatabase() {

	// DAO'lara erişim sağlayan abstract fonksiyonlar
	abstract fun transactionDao(): TransactionDao
	abstract fun categoryDao(): CategoryDao
	abstract fun accountDao(): AccountDao
	abstract fun customerDao(): CustomerDao
	abstract fun productDao(): ProductDao
	abstract fun invoiceDao(): InvoiceDao
	abstract fun invoiceItemDao(): InvoiceItemDao

	companion object {
		// Singleton pattern - Tek instance oluştur
		@Volatile // Farklı thread'lerden erişim için
		private var INSTANCE: FinanceDatabase? = null

		// Migration örneği - version 1'den 2'ye geçiş için
		private val MIGRATION_1_2 = object : Migration(1, 2) {
			override fun migrate(database: SupportSQLiteDatabase) {
				// Örnek: Yeni bir kolon ekleme
				// database.execSQL("ALTER TABLE transactions ADD COLUMN description TEXT")
			}
		}

		// Veritabanı instance'ını getir
		fun getDatabase(context: Context): FinanceDatabase {
			// Eğer instance yoksa oluştur
			return INSTANCE ?: synchronized(this) {
				val instance = Room.databaseBuilder(
					context.applicationContext,
					FinanceDatabase::class.java,
					"finance_database" // Veritabanı dosya adı
				)
					// Geliştirme aşamasında kullan, üretimde migration'ları ekle
					.fallbackToDestructiveMigration()
					// Migration'lar için (üretimde kullan):
					// .addMigrations(MIGRATION_1_2)
					// Test için ana thread'de sorgu çalıştırma (üretimde kullanma):
					// .allowMainThreadQueries()
					.build()

				INSTANCE = instance
				instance
			}
		}

		// Veritabanını güvenli şekilde kapat
		fun closeDatabase() {
			INSTANCE?.let { database ->
				if (database.isOpen) {
					database.close()
				}
			}
			INSTANCE = null
		}

		// Test için veritabanını sıfırla
		fun destroyInstance() {
			INSTANCE = null
		}
	}
}