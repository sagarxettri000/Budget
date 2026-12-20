package com.budget.money.di

import android.app.Application
import com.budget.money.data.local.DatabaseKeyManager
import com.budget.money.data.local.BudgetDatabase
import com.budget.money.data.repo.FinanceRepository
import com.budget.money.data.repo.ExchangeRateRepository
import com.budget.money.data.repo.SettingsRepository
import com.budget.money.domain.export.ExportManager
import com.budget.money.reminder.DailyReminderScheduler
import com.budget.money.reminder.CommitmentReminderScheduler
import kotlinx.coroutines.Deferred

/**
 * Explicit, constructor-injected dependency container. Keeping DI manual for V1 removes
 * annotation-processing risk and makes the wiring auditable.
 */
class AppContainer(
    private val application: Application,
    private val sqlCipherReady: Deferred<Unit>,
) {

    suspend fun awaitSqlCipherReady() = sqlCipherReady.await()

    val settingsRepository: SettingsRepository by lazy { SettingsRepository(application) }

    val database: BudgetDatabase by lazy {
        BudgetDatabase.build(application, DatabaseKeyManager.loadOrCreate(application))
    }

    val financeRepository: FinanceRepository by lazy { FinanceRepository(database) }

    val exchangeRateRepository: ExchangeRateRepository by lazy { ExchangeRateRepository(application) }

    val exportManager: ExportManager by lazy { ExportManager(application, financeRepository) }

    val dailyReminderScheduler: DailyReminderScheduler by lazy { DailyReminderScheduler(application) }

    val commitmentReminderScheduler: CommitmentReminderScheduler by lazy { CommitmentReminderScheduler(application) }
}
