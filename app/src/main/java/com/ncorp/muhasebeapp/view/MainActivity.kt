package com.ncorp.muhasebeapp.view

import android.os.Bundle
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.ui.NavigationUI
import com.google.android.material.card.MaterialCardView
import com.ncorp.muhasebeapp.R

class MainActivity : AppCompatActivity() {

	// Navigation controller fragmentlar arası geçişi sağlar
	private lateinit var navController: NavController

	// Bottom nav item containerlar (LinearLayout)
	private lateinit var navHome: LinearLayout
	private lateinit var navTransactions: LinearLayout
	private lateinit var navSettings: LinearLayout

	// MaterialCardView: bottom bar container (isteğe bağlı)
	private lateinit var customBottomNavCard: MaterialCardView

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)

		// activity_main.xml layout'unu set ediyoruz
		setContentView(R.layout.activity_main)

		// NavController'ı FragmentContainerView ID'si ile alıyoruz.
		navController = findNavController(R.id.fragmentContainerView)

		// Custom Bottom Navigation bar içindeki item'ları findViewById ile buluyoruz
		navHome = findViewById(R.id.navHome)
		navTransactions = findViewById(R.id.navTransactions)
		navSettings = findViewById(R.id.navSettings)
		customBottomNavCard = findViewById(R.id.customBottomNavCard)

		// Başlangıçta "Anasayfa" seçili olacak, bu yüzden vurgula
		highlightNavItem(navHome)

		// Nav item'lara tıklama olayı ekle
		/*navHome.setOnClickListener {
			// Navigation Component ile Anasayfa fragmentına git
			navController.navigate(R.id.homeFragment)
			highlightNavItem(navHome)
		}

		navTransactions.setOnClickListener {
			navController.navigate(R.id.transactionListFragment)
			highlightNavItem(navTransactions)
		}

		navSettings.setOnClickListener {
			navController.navigate(R.id.settingsFragment)
			highlightNavItem(navSettings)
		}*/

		// Eğer navigation işlemi manuel değilse (örneğin sistem back veya NavGraph yönlendirmeleri)
		// seçili item'ın renginin otomatik güncellenmesi için listener ekleyebilirsin:
		navController.addOnDestinationChangedListener { _, destination, _ ->
			when (destination.id) {
				R.id.homeFragment -> highlightNavItem(navHome)
				R.id.transactionListFragment -> highlightNavItem(navTransactions)
				R.id.settingsFragment -> highlightNavItem(navSettings)
				else -> resetAllNavItems()
			}
		}
	}

	/**
	 * Seçilen nav item'ı vurgular.
	 * @param selectedNav Seçili olan LinearLayout (nav item)
	 */
	private fun highlightNavItem(selectedNav: LinearLayout) {
		val context = this
		// Tema uyumlu renkler: seçili ve varsayılan renkler
		val selectedColor = ContextCompat.getColor(context, R.color.purple_500)
		val defaultColor = ContextCompat.getColor(context, R.color.onSurfaceVariant)

		val navItems = listOf(navHome, navTransactions, navSettings)

		navItems.forEach { nav ->
			// Her nav item'ın içindeki icon ve label'ı alıyoruz
			val icon = nav.getChildAt(0) as ImageView
			val label = nav.getChildAt(1) as TextView

			if (nav == selectedNav) {
				// Seçili item: canlı renk ve büyütme animasyonu
				icon.setColorFilter(selectedColor)
				label.setTextColor(selectedColor)
				icon.animate().scaleX(1.2f).scaleY(1.2f).setDuration(150).start()
				label.animate().scaleX(1.1f).scaleY(1.1f).setDuration(150).start()
			} else {
				// Diğerleri varsayılan renge döner ve boyutları küçülür
				icon.setColorFilter(defaultColor)
				label.setTextColor(defaultColor)
				icon.animate().scaleX(1f).scaleY(1f).setDuration(150).start()
				label.animate().scaleX(1f).scaleY(1f).setDuration(150).start()
			}
		}
	}

	/**
	 * Tüm nav itemları default renge döndürür.
	 */
	private fun resetAllNavItems() {
		val context = this
		val defaultColor = ContextCompat.getColor(context, R.color.onSurfaceVariant)

		val navItems = listOf(navHome, navTransactions, navSettings)
		navItems.forEach { nav ->
			val icon = nav.getChildAt(0) as ImageView
			val label = nav.getChildAt(1) as TextView
			icon.setColorFilter(defaultColor)
			label.setTextColor(defaultColor)
			icon.animate().scaleX(1f).scaleY(1f).setDuration(150).start()
			label.animate().scaleX(1f).scaleY(1f).setDuration(150).start()
		}
	}
}
