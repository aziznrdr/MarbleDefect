package com.example.marbledefect.ml

data class DefectResult(
    val defectType: String,
    val confidence: Float,
    val grade: String
)