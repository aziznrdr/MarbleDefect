package com.example.marbledefect.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.marbledefect.data.Analysis
import com.example.marbledefect.data.AppDatabase
import com.example.marbledefect.ml.DefectResult
import com.example.marbledefect.ml.TFLiteDefectClassifier
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ResultViewModel(app: Application) : AndroidViewModel(app) {

    private val dao = AppDatabase.getInstance(app).analysisDao()
    private val classifier by lazy { TFLiteDefectClassifier(app) }

    private val _result = MutableLiveData<DefectResult>()
    val result: LiveData<DefectResult> = _result

    private var started = false

    fun analyze(imagePath: String) {
        if (started) return
        started = true

        viewModelScope.launch {
            val r = withContext(Dispatchers.Default) { classifier.classify(imagePath) }
            dao.insert(
                Analysis(
                    imagePath = imagePath,
                    defectType = r.defectType,
                    confidence = r.confidence,
                    grade = r.grade
                )
            )
            _result.value = r
        }
    }

    override fun onCleared() {
        classifier.close()
        super.onCleared()
    }
}