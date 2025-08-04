package com.ncorp.muhasebeapp.utils

import androidx.room.TypeConverter
import java.util.Date

// ===========================================
// TİP DÖNÜŞTÜRÜCÜLERİ (TYPE CONVERTERS)
// ===========================================

// Room veritabanında desteklenmeyen tipleri dönüştürmek için
class Converters {

	// Date'i Long'a çevir (veritabanında saklamak için)
	@TypeConverter
	fun fromTimestamp(value: Long?): Date? {
		return value?.let { Date(it) }
	}

	// Long'u Date'e çevir (veritabanından okurken)
	@TypeConverter
	fun dateToTimestamp(date: Date?): Long? {
		return date?.time
	}
}