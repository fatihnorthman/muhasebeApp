package com.ncorp.muhasebeapp.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.ncorp.muhasebeapp.databinding.FragmentAddTransactionBinding

/**
 * Kullanıcının gelir veya gider eklemesini sağlayan fragment.
 * ViewBinding kullanılarak XML'deki bileşenlere erişilir.
 */
class AddTransactionFragment : Fragment() {

	// ViewBinding değişkeni tanımlanır
	private var _binding: FragmentAddTransactionBinding? = null
	private val binding get() = _binding!!

	// onCreateView: Fragment görünümünü oluşturur
	override fun onCreateView(
		inflater: LayoutInflater, container: ViewGroup?,
		savedInstanceState: Bundle?
	): View {
		// ViewBinding başlatılır
		_binding = FragmentAddTransactionBinding.inflate(inflater, container, false)
		return binding.root
	}

	// onViewCreated: Görünüm oluşturulduktan sonra çalışır
	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		super.onViewCreated(view, savedInstanceState)

		// Kaydet butonuna tıklandığında
		binding.btnSave.setOnClickListener {
			val amount = binding.etAmount.text.toString()
			val desc = binding.etDescription.text.toString()

			if (amount.isNotBlank() && desc.isNotBlank()) {
				Toast.makeText(requireContext(), "İşlem eklendi: $amount TL", Toast.LENGTH_SHORT).show()
				// Buraya veri kaydetme işlemi gelecek (Room vs.)
			} else {
				Toast.makeText(requireContext(), "Lütfen tüm alanları doldurun", Toast.LENGTH_SHORT).show()
			}
		}
	}

	// Bellek sızıntılarını önlemek için binding null yapılır
	override fun onDestroyView() {
		super.onDestroyView()
		_binding = null
	}
}
