package com.soaint.appmenu.core.rom

import androidx.room.Database
import androidx.room.RoomDatabase
import com.soaint.appmenu.features.login.data.local.dao.UserDao
import com.soaint.appmenu.features.login.data.local.entity.UserEntity
import com.soaint.appmenu.features.record.data.local.dao.RecordQueryDAO
import com.soaint.appmenu.features.record.data.local.entity.RecordQueryEntity
import com.soaint.appmenu.features.transaction.data.local.dao.TransactionDAO
import com.soaint.appmenu.features.transaction.data.local.entity.TransactionEntity

@Database(
    entities = [
        UserEntity::class,
        RecordQueryEntity::class,
        TransactionEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase: RoomDatabase() {

    abstract fun userDao(): UserDao

    abstract fun recordQuery(): RecordQueryDAO

    abstract fun transactionQuery(): TransactionDAO

}