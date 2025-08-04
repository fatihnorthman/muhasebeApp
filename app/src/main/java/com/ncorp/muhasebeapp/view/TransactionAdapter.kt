package com.ncorp.muhasebeapp.view

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.ncorp.muhasebeapp.data.model.Transaction
import com.ncorp.muhasebeapp.databinding.ItemTransactionBinding
import java.text.SimpleDateFormat
import java.util.*

// RecyclerView Adapter'ı: transactionList listesindeki işlemleri ekrana bağlar.
// ViewHolder ile her liste elemanının görsel bileşenlerine erişim sağlar.
class TransactionAdapter(
	private var transactionList: List<Transaction>
) : RecyclerView.Adapter<TransactionAdapter.TransactionViewHolder>() {

	// ViewHolder, her item_transaction.xml görünümünü temsil eder.
	inner class TransactionViewHolder(val binding: ItemTransactionBinding) : RecyclerView.ViewHolder(binding.root)

	// LayoutInflater ile item görünümünü oluştururuz.
	override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
		val binding = ItemTransactionBinding.inflate(LayoutInflater.from(parent.context), parent, false)
		return TransactionViewHolder(binding)
	}

	// Listemizde kaç item varsa o kadar ViewHolder döner.
	override fun getItemCount(): Int = transactionList.size

	// Her item için verileri buradan bağlarız.
	override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
		val transaction = transactionList[position]

		// Kategori adını TextView'a yazıyoruz.
		holder.binding.tvCategory.text = transaction.category

		// Tutarı "₺" sembolü ve 2 ondalık basamakla formatlıyoruz.
		val formattedAmount = "₺%.2f".format(transaction.amount)
		holder.binding.tvAmount.text = formattedAmount

		// İşlem türüne göre (gelir/gider) tutarın rengini ayarlıyoruz.
		// Gelir için yeşil, gider için kırmızı.
		val context = holder.binding.root.context
		val colorResId = if (transaction.type == "income") {
			android.R.color.holo_green_dark
		} else {
			android.R.color.holo_red_dark
		}
		holder.binding.tvAmount.setTextColor(context.getColor(colorResId))

		// İşlem tarihini okunabilir bir formata çeviriyoruz.
		val sdf = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
		val dateString = sdf.format(Date(transaction.date))
		holder.binding.tvDate.text = dateString

		// Eğer not varsa göster, yoksa boş bırak veya "-" yaz.
		holder.binding.tvNote.text = if (transaction.note.isNotBlank()) transaction.note else "-"
	}

	// Adapter'a yeni liste geldiğinde çağrılır, listeyi yeniler.
	fun updateList(newList: List<Transaction>) {
		transactionList = newList
		notifyDataSetChanged() // Tüm listeyi yeniler, performans için DiffUtil tercih edilebilir.
	}
}
