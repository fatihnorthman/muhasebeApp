package com.ncorp.muhasebeapp.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.ncorp.muhasebeapp.AppApplication
import com.ncorp.muhasebeapp.databinding.FragmentTransactionListBinding
import com.ncorp.muhasebeapp.viewmodel.TransactionViewModel
import com.ncorp.muhasebeapp.viewmodel.TransactionViewModelFactory

// İşlem listesini gösteren fragment sınıfı.
// Fragment’lar Activity’nin parçalarıdır, UI'nın bölümlerini temsil eder.
class TransactionListFragment : Fragment() {

	// ViewBinding için nullable değişken (bellek yönetimi için)
	private var _binding: FragmentTransactionListBinding? = null
	private val binding get() = _binding!!

	// ViewModel, uygulamanın veri katmanını yönetir.
	// ViewModelFactory ile repository örneğini veririz.
	private val viewModel: TransactionViewModel by viewModels {
		val repository = (requireActivity().application as AppApplication).repository
		TransactionViewModelFactory(repository)
	}

	// RecyclerView adapter'ı (listeyi göstermek için)
	private lateinit var adapter: TransactionAdapter

	// Fragment'ın UI'sı oluşturulurken çağrılır.
	override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
		// Layout'u bağla (ViewBinding)
		_binding = FragmentTransactionListBinding.inflate(inflater, container, false)
		return binding.root
	}

	// UI hazırlandıktan sonra yapılacaklar burada.
	override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
		super.onViewCreated(view, savedInstanceState)

		// Adapter'ı başlangıçta boş liste ile başlatıyoruz.
		adapter = TransactionAdapter(emptyList())

		// RecyclerView için LinearLayoutManager ile dikey liste kuruyoruz.
		binding.rvTransactions.layoutManager = LinearLayoutManager(requireContext())
		binding.rvTransactions.adapter = adapter

		// ViewModel'deki tüm işlemleri gözlemliyoruz.
		// Veri değiştiğinde otomatik olarak çağrılır.
		viewModel.allTransactions.observe(viewLifecycleOwner) { transactions ->
			// Gelen verilerle adapter listesini güncelle
			adapter.updateList(transactions)
		}

	}

	// Fragment view yok edilirken (örneğin ekran kapanırken) binding null yapılır.
	override fun onDestroyView() {
		super.onDestroyView()
		_binding = null
	}
}
