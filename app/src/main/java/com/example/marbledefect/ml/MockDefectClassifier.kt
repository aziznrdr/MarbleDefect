package com.example.marbledefect.ml

import kotlin.random.Random

class MockDefectClassifier : DefectClassifier {

    private val types = listOf(
        "saglam", "catlak", "leke", "oyuk", "kirik", "renk_farki"
    )

    override fun classify(imagePath: String): DefectResult {
        val type = types.random()
        val confidence = 0.70f + Random.nextFloat() * 0.29f
        val grade = when (type) {
            "saglam" -> "A"
            "leke", "renk_farki", "oyuk" -> "B"
            else -> "C"
        }
        return DefectResult(type, confidence, grade)
    }
}