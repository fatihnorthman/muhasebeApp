package com.ncorp.muhasebeapp.view

import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.core.view.WindowCompat
import androidx.navigation.fragment.NavHostFragment
import com.ncorp.muhasebeapp.R

class MainActivity : AppCompatActivity() {

	// Bottom navigation itemları için referanslar
	private lateinit var navHome: LinearLayout
	private lateinit var navList: LinearLayout
	private lateinit var navAdd: LinearLayout
	private lateinit var navSettings: LinearLayout

	override fun onCreate(savedInstanceState: Bundle?) {
		super.onCreate(savedInstanceState)

		// Edge-to-edge görünümü etkinleştiriyoruz:
		enableEdgeToEdge()

		setContentView(R.layout.activity_main) // XML layout dosyan

		// Status bar ve navigation bar ikon renkleri (isteğe bağlı, uyumlu renkler seç)
		val windowInsetsController = WindowInsetsControllerCompat(window, window.decorView)
		windowInsetsController.isAppearanceLightStatusBars = false      // Status bar ikonları beyaz
		windowInsetsController.isAppearanceLightNavigationBars = false  // Navigation bar ikonları beyaz

		// FragmentContainerView'den NavController'ı alıyoruz
		val navHostFragment =
			supportFragmentManager.findFragmentById(R.id.fragmentContainerView) as NavHostFragment
		val navController = navHostFragment.navController

		// Buton referanslarını bulalım
		navHome = findViewById(R.id.navHome)
		navList = findViewById(R.id.navList)
		navAdd = findViewById(R.id.navAdd)
		navSettings = findViewById(R.id.navSettings)

		// Başlangıçta Home seçili olsun
		setSelectedNavItem(navHome)

		// Tıklama olaylarını tanımla ve fragmentlere geçiş yap
		navHome.setOnClickListener {
			navController.navigate(R.id.homeFragment)
			setSelectedNavItem(navHome)
		}

		navList.setOnClickListener {
			navController.navigate(R.id.transactionListFragment)
			setSelectedNavItem(navList)
		}

		navAdd.setOnClickListener {
			navController.navigate(R.id.addTransactionFragment)
			setSelectedNavItem(null) // Ekle butonu aktif değil, ayrı sayfa gibi
		}

		navSettings.setOnClickListener {
			navController.navigate(R.id.settingsFragment)
			setSelectedNavItem(navSettings)
		}

		// NavController fragment değiştiğinde bottom bar ikonlarını güncelleyelim
		navController.addOnDestinationChangedListener { _, destination, _ ->
			when (destination.id) {
				R.id.homeFragment -> setSelectedNavItem(navHome)
				R.id.transactionListFragment -> setSelectedNavItem(navList)
				R.id.settingsFragment -> setSelectedNavItem(navSettings)
				R.id.addTransactionFragment -> setSelectedNavItem(null)
				else -> setSelectedNavItem(null)
			}
		}

		// FragmentContainerView'e üstten status bar yüksekliği kadar padding ver
		val fragmentContainer = findViewById<View>(R.id.fragmentContainerView)
		ViewCompat.setOnApplyWindowInsetsListener(fragmentContainer) { view, insets ->
			val systemBarsInsets = insets.getInsets(WindowInsetsCompat.Type.systemBars())
			view.setPadding(
				view.paddingLeft,
				systemBarsInsets.top,  // Üstten status bar yüksekliği kadar boşluk
				view.paddingRight,
				0                      // Alttan padding vermiyoruz, alt bar var
			)
			insets
		}

		// Custom bottom bar için navigation bar yüksekliği kadar alt padding ekle
		val bottomNavCard = findViewById<View>(R.id.customBottomNavCard)
		ViewCompat.setOnApplyWindowInsetsListener(bottomNavCard) { view, insets ->
			val navBarInsets = insets.getInsets(WindowInsetsCompat.Type.navigationBars())
			view.setPadding(
				view.paddingLeft,
				view.paddingTop,
				view.paddingRight,
				navBarInsets.bottom    // Navigation bar yüksekliği kadar alt boşluk
			)
			insets
		}
	}

	/**
	 * Seçili olan nav item'un ikon rengini aktif yapar, diğerlerini pasif yapar
	 * @param selected: Seçili olan LinearLayout (nav item) ya da null
	 */
	private fun setSelectedNavItem(selected: LinearLayout?) {
		// Tüm ikonları pasifleştir
		setNavItemTint(navHome, R.color.nav_icon_inactive)
		setNavItemTint(navList, R.color.nav_icon_inactive)
		setNavItemTint(navSettings, R.color.nav_icon_inactive)

		// Seçili olan varsa aktif rengi ver
		when (selected?.id) {
			R.id.navHome -> setNavItemTint(navHome, R.color.nav_icon_tint)
			R.id.navList -> setNavItemTint(navList, R.color.nav_icon_tint)
			R.id.navSettings -> setNavItemTint(navSettings, R.color.nav_icon_tint)
			else -> { /* Hiçbir şey yapma */ }
		}
	}

	/**
	 * Verilen navItem içindeki ImageView'ın renk filtresini ayarlar
	 * @param navItem: LinearLayout içindeki ikonun olduğu item
	 * @param colorResId: Renk kaynağı id'si
	 */
	private fun setNavItemTint(navItem: LinearLayout, colorResId: Int) {
		val color = ContextCompat.getColor(this, colorResId)
		val imageView = navItem.findViewById<android.widget.ImageView>(
			when (navItem.id) {
				R.id.navHome -> R.id.iconHome
				R.id.navList -> R.id.iconList
				R.id.navSettings -> R.id.iconSettings
				else -> 0
			}
		)
		imageView?.setColorFilter(color)
	}
}
