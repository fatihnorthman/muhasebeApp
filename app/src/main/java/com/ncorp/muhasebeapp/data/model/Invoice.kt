package com.ncorp.muhasebeapp.data.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey


// 6. INVOICE ENTİTY (FATURA TABLOSU)
// Fatura bilgilerini tutar
@Entity(tableName = "invoices")
data class Invoice(
	@PrimaryKey(autoGenerate = true)
	val id: Long = 0,

	@ColumnInfo(name = "invoice_number")
	val invoiceNumber: String, // Fatura numarası

	@ColumnInfo(name = "customer_id")
	val customerId: Long, // Hangi müşteriye ait

	@ColumnInfo(name = "total_amount")
	val totalAmount: Double, // Toplam tutar

	val status: String, // "ÖDENMEZ", "ÖDENDİ", "İPTAL"

	@ColumnInfo(name = "created_date")
	val createdDate: Long, // Oluşturulma tarihi

	@ColumnInfo(name = "due_date")
	val dueDate: Long, // Vade tarihi

	val notes: String? = null // Notlar
)