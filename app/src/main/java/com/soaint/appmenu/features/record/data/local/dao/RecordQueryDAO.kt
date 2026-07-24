package com.soaint.appmenu.features.record.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.soaint.appmenu.features.record.data.local.entity.RecordQueryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface RecordQueryDAO {

    @Query("SELECT * FROM record ORDER BY id DESC")
    fun getRecords(): Flow<List<RecordQueryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveRecord(records: List<RecordQueryEntity>)

    @Delete
    suspend fun delete(
        record: RecordQueryEntity
    )

}