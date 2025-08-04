package com.ncorp.muhasebeapp.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

// 7. INVOICE ITEM ENTİTY (FATURA KALEMI TABLOSU)
// Faturadaki her bir ürün kalemi için
@Entity(
	tableName = "invoice_items",
	foreignKeys = [
		ForeignKey(
			entity = Invoice::class,
			parentColumns = ["id"],
			childColumns = ["invoice_id"],
			onDelete = ForeignKey.CASCADE // Fatura silinince kalemleri de silinir
		)
	]
)
data class InvoiceItem(
	@PrimaryKey(autoGenerate = true)
	val id: Long = 0,

	@ColumnInfo(name = "invoice_id")
	val invoiceId: Long, // Hangi faturaya ait

	@ColumnInfo(name = "product_id")
	val productId: Long, // Hangi ürün

	val quantity: Double, // Miktar

	@ColumnInfo(name = "unit_price")
	val unitPrice: Double, // Birim fiyat

	@ColumnInfo(name = "total_price")
	val totalPrice: Double, // Toplam fiyat (miktar x birim fiyat)

	val discount: Double = 0.0 // İndirim oranı
)