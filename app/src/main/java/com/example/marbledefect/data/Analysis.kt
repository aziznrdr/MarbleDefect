package com.example.marbledefect.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "analyses")
data class Analysis(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val imagePath: String,
    val defectType: String,
    val confidence: Float,
    val grade: String,
    val createdAt: Long = System.currentTimeMillis()
)