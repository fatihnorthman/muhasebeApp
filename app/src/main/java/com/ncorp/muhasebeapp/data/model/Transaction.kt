package com.ncorp.muhasebeapp.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

// Bu veri sınıfı (data class), her bir gelir veya gider işlemini temsil eder.
// Room kütüphanesi bu sınıfı tabloya dönüştürür ve işlemleri bu tablo üzerinden yapar.

// @Entity anotasyonu, bu sınıfın veritabanında bir tablo olacağını belirtir.
// tableName ile bu tablonun adını "transactions" olarak belirliyoruz.
@Entity(tableName = "transactions")
data class Transaction(

	// @PrimaryKey, bu alanın tablonun birincil anahtarı olduğunu belirtir.
	// autoGenerate = true dediğimiz için Room her işlem için ID'yi otomatik olarak verecek.
	@PrimaryKey(autoGenerate = true)
	val id: Int = 0,

	// type alanı işlemin türünü belirler: "income" (gelir) veya "expense" (gider)
	val type: String,

	// amount, işlemin parasal tutarını ifade eder. Örneğin 1500.0 TL gibi.
	val amount: Double,

	// category, işlemin ait olduğu kategoriyi belirtir. Örnek: "Market", "Kira", "Maaş"
	val category: String,

	// date, işlemin hangi tarihte yapıldığını temsil eder.
	// long türünde timestamp formatında tutulur (örneğin: 1691142342233)
	val date: Long,

	// note alanı, kullanıcıdan alınan açıklama ya da not bilgisini içerir.
	val note: String
)
