package com.example.marbledefect.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AnalysisDao {

    @Insert
    suspend fun insert(analysis: Analysis): Long

    @Delete
    suspend fun delete(analysis: Analysis)

    @Query("SELECT * FROM analyses ORDER BY createdAt DESC")
    fun getAll(): Flow<List<Analysis>>

    @Query("SELECT * FROM analyses WHERE id = :id")
    suspend fun getById(id: Long): Analysis?
}