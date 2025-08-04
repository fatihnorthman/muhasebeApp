package com.ncorp.muhasebeapp.data.dao

import androidx.room.*
import com.ncorp.muhasebeapp.data.model.Account
import kotlinx.coroutines.flow.Flow

@Dao
interface AccountDao {

	// ===========================================
	// TEMEL CRUD İŞLEMLERİ
	// ===========================================

	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun insertAccount(account: Account): Long

	@Insert(onConflict = OnConflictStrategy.REPLACE)
	suspend fun insertAccounts(accounts: List<Account>)

	@Update
	suspend fun updateAccount(account: Account)

	@Delete
	suspend fun deleteAccount(account: Account)

	@Query("DELETE FROM accounts WHERE id = :id")
	suspend fun deleteAccountById(id: Long)

	// ===========================================
	// SORGULAR
	// ===========================================

	@Query("SELECT * FROM accounts WHERE id = :id")
	suspend fun getAccountById(id: Long): Account?

	@Query("SELECT * FROM accounts WHERE id = :id")
	fun getAccountByIdFlow(id: Long): Flow<Account?>

	@Query("SELECT * FROM accounts ORDER BY name ASC")
	fun getAllAccountsFlow(): Flow<List<Account>>

	@Query("SELECT * FROM accounts ORDER BY name ASC")
	suspend fun getAllAccounts(): List<Account>

	@Query("SELECT * FROM accounts WHERE is_active = 1 ORDER BY name ASC")
	fun getActiveAccountsFlow(): Flow<List<Account>>

	@Query("SELECT * FROM accounts WHERE is_active = 1 ORDER BY name ASC")
	suspend fun getActiveAccounts(): List<Account>

	@Query("SELECT * FROM accounts WHERE type = :type ORDER BY name ASC")
	fun getAccountsByTypeFlow(type: String): Flow<List<Account>>

	@Query("SELECT * FROM accounts WHERE type = :type ORDER BY name ASC")
	suspend fun getAccountsByType(type: String): List<Account>

	// ===========================================
	// BAKİYE İŞLEMLERİ
	// ===========================================

	@Query("UPDATE accounts SET current_balance = current_balance + :amount WHERE id = :accountId")
	suspend fun increaseBalance(accountId: Long, amount: Double)

	@Query("UPDATE accounts SET current_balance = current_balance - :amount WHERE id = :accountId")
	suspend fun decreaseBalance(accountId: Long, amount: Double)

	@Query("UPDATE accounts SET current_balance = :newBalance WHERE id = :accountId")
	suspend fun updateBalance(accountId: Long, newBalance: Double)

	@Query("SELECT current_balance FROM accounts WHERE id = :accountId")
	suspend fun getAccountBalance(accountId: Long): Double?

	@Query("SELECT current_balance FROM accounts WHERE id = :accountId")
	fun getAccountBalanceFlow(accountId: Long): Flow<Double?>

	// ===========================================
	// HESAP DURUMU İŞLEMLERİ
	// ===========================================

	@Query("UPDATE accounts SET is_active = :isActive WHERE id = :accountId")
	suspend fun updateAccountStatus(accountId: Long, isActive: Boolean)

	@Query("UPDATE accounts SET is_active = 0 WHERE id = :accountId")
	suspend fun deactivateAccount(accountId: Long)

	@Query("UPDATE accounts SET is_active = 1 WHERE id = :accountId")
	suspend fun activateAccount(accountId: Long)

	// ===========================================
	// İSTATİSTİK VE RAPOR SORGULARI
	// ===========================================

	@Query("SELECT SUM(current_balance) FROM accounts WHERE is_active = 1")
	suspend fun getTotalBalance(): Double?

	@Query("SELECT SUM(current_balance) FROM accounts WHERE is_active = 1")
	fun getTotalBalanceFlow(): Flow<Double?>

	@Query("SELECT SUM(current_balance) FROM accounts WHERE type = :type AND is_active = 1")
	suspend fun getTotalBalanceByType(type: String): Double?

	@Query("SELECT SUM(current_balance) FROM accounts WHERE type = :type AND is_active = 1")
	fun getTotalBalanceByTypeFlow(type: String): Flow<Double?>

	@Query("SELECT COUNT(*) FROM accounts WHERE is_active = 1")
	suspend fun getActiveAccountCount(): Int

	@Query("SELECT COUNT(*) FROM accounts")
	suspend fun getTotalAccountCount(): Int

	// ===========================================
	// ARAMA İŞLEMLERİ
	// ===========================================

	@Query("SELECT * FROM accounts WHERE name LIKE '%' || :searchQuery || '%' ORDER BY name ASC")
	fun searchAccountsFlow(searchQuery: String): Flow<List<Account>>

	@Query("SELECT * FROM accounts WHERE name LIKE '%' || :searchQuery || '%' ORDER BY name ASC")
	suspend fun searchAccounts(searchQuery: String): List<Account>

	@Query("SELECT * FROM accounts WHERE account_number LIKE '%' || :accountNumber || '%'")
	suspend fun searchByAccountNumber(accountNumber: String): List<Account>

	// ===========================================
	// BULK İŞLEMLER
	// ===========================================

	@Query("DELETE FROM accounts")
	suspend fun deleteAllAccounts()

	@Query("UPDATE accounts SET is_active = 0")
	suspend fun deactivateAllAccounts()

	@Query("SELECT * FROM accounts WHERE current_balance < 0")
	suspend fun getAccountsWithNegativeBalance(): List<Account>

	@Query("SELECT * FROM accounts WHERE current_balance < 0")
	fun getAccountsWithNegativeBalanceFlow(): Flow<List<Account>>
}