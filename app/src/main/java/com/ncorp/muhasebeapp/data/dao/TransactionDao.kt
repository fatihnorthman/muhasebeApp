package com.ncorp.muhasebeapp.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.ncorp.muhasebeapp.data.model.Transaction

// DAO (Data Access Object), veritabanıyla nasıl etkileşime geçileceğini tanımlar.
// Yani veritabanına nasıl veri ekleneceğini, silineceğini, güncelleneceğini ve listeleneceğini burada belirtiriz.

@Dao
interface TransactionDao {

	// Yeni bir işlem eklemek için kullanılır.
	// onConflict = REPLACE: aynı ID'ye sahip bir kayıt varsa eskisini silip yenisini ekler.
	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun insert(transaction: Transaction)

	// Var olan bir işlemi güncellemek için kullanılır.
	@Update
	suspend fun update(transaction: Transaction)

	// Belirli bir işlemi silmek için kullanılır.
	@Delete
	suspend fun delete(transaction: Transaction)

	// Tüm işlemleri tarihine göre sıralı şekilde getirir.
	// LiveData sayesinde bu liste otomatik olarak güncellenir (örneğin veri değiştiğinde ekran yenilenir).
	@Query("SELECT * FROM transactions ORDER BY date DESC")
	fun getAllTransactions(): LiveData<List<Transaction>>

	// Gelir türündeki tüm işlemlerin toplam miktarını hesaplar.
	// NULL dönerse (veri yoksa) bile sorun yaşamamak için Double? (nullable) kullanıyoruz.
	@Query("SELECT SUM(amount) FROM transactions WHERE type = 'income'")
	fun getTotalIncome(): LiveData<Double?>

	// Gider türündeki işlemlerin toplamını hesaplar.
	@Query("SELECT SUM(amount) FROM transactions WHERE type = 'expense'")
	fun getTotalExpense(): LiveData<Double?>
}
