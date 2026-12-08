package com.example.marbledefect.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.example.marbledefect.data.Analysis
import com.example.marbledefect.data.AppDatabase
import kotlinx.coroutines.launch
import java.io.File

class HistoryViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = AppDatabase.getInstance(app).analysisDao()

    val analyses: LiveData<List<Analysis>> = dao.getAll().asLiveData()

    fun delete(analysis: Analysis) {
        viewModelScope.launch {
            dao.delete(analysis)
            File(analysis.imagePath).delete()
        }
    }
}