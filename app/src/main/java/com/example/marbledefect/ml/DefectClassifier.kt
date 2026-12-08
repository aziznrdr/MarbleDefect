package com.example.marbledefect.ml

interface DefectClassifier {
    fun classify(imagePath: String): DefectResult
}