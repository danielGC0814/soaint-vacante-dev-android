package com.soaint.appmenu.features.record.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName="record")
data class RecordQueryEntity (
    @PrimaryKey(autoGenerate = true)
    val id: Int=0,
    val name: String,
    val age: Int,
    val levelOfEducation: String
)