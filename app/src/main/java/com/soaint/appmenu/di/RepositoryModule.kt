package com.soaint.appmenu.di

import com.soaint.appmenu.features.login.data.LoginRepositoryImpl
import com.soaint.appmenu.features.login.domain.LoginRepository
import com.soaint.appmenu.features.record.data.RecordQueryRepositoryImpl
import com.soaint.appmenu.features.record.query.domain.RecordRepository
import com.soaint.appmenu.features.transaction.data.TransactionRepositoryImpl
import com.soaint.appmenu.features.transaction.domain.TransactionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindRepositoryLogin(
        repository: LoginRepositoryImpl
    ): LoginRepository

    @Binds
    abstract fun bindRecordQueryRepository(
        repository: RecordQueryRepositoryImpl
    ): RecordRepository

    @Binds
    abstract fun bindTransactionRepository(
        repository: TransactionRepositoryImpl
    ): TransactionRepository

}