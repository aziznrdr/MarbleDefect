package com.example.marbledefect.util

fun defectDisplayName(type: String): String = when (type) {
    "saglam" -> "Sağlam (kusur yok)"
    "catlak" -> "Çatlak"
    "leke" -> "Leke"
    "oyuk" -> "Oyuk / gözenek"
    "kirik" -> "Kırık"
    "renk_farki" -> "Renk farkı"
    else -> type
}

fun gradeFor(type: String): String = when (type) {
    "saglam" -> "A"
    "leke", "oyuk", "renk_farki" -> "B"
    else -> "C"
}