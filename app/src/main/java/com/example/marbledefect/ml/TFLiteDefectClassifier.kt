package com.example.marbledefect.ml

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import com.example.marbledefect.util.gradeFor
import org.tensorflow.lite.Interpreter
import java.nio.ByteBuffer
import java.nio.ByteOrder

class TFLiteDefectClassifier(context: Context) : DefectClassifier {

    private val interpreter: Interpreter
    private val labels: List<String>

    init {
        val modelBytes = context.assets.open(MODEL_FILE).use { it.readBytes() }
        val modelBuffer = ByteBuffer.allocateDirect(modelBytes.size)
            .order(ByteOrder.nativeOrder())
        modelBuffer.put(modelBytes)
        modelBuffer.rewind()
        interpreter = Interpreter(modelBuffer)

        labels = context.assets.open(LABELS_FILE).bufferedReader().readLines()
            .map { it.trim() }
            .filter { it.isNotEmpty() }
    }

    override fun classify(imagePath: String): DefectResult {
        val options = BitmapFactory.Options().apply { inSampleSize = 2 }
        val bitmap = BitmapFactory.decodeFile(imagePath, options)
            ?: return DefectResult("bilinmiyor", 0f, "-")
        val scaled = Bitmap.createScaledBitmap(bitmap, INPUT_SIZE, INPUT_SIZE, true)

        val input = ByteBuffer.allocateDirect(4 * INPUT_SIZE * INPUT_SIZE * 3)
            .order(ByteOrder.nativeOrder())
        val pixels = IntArray(INPUT_SIZE * INPUT_SIZE)
        scaled.getPixels(pixels, 0, INPUT_SIZE, 0, 0, INPUT_SIZE, INPUT_SIZE)
        for (p in pixels) {
            input.putFloat(((p shr 16) and 0xFF).toFloat())
            input.putFloat(((p shr 8) and 0xFF).toFloat())
            input.putFloat((p and 0xFF).toFloat())
        }
        input.rewind()

        val output = Array(1) { FloatArray(labels.size) }
        interpreter.run(input, output)

        val scores = output[0]
        val best = scores.indices.maxByOrNull { scores[it] } ?: 0
        val type = labels[best]
        return DefectResult(type, scores[best], gradeFor(type))
    }

    fun close() {
        interpreter.close()
    }

    companion object {
        private const val MODEL_FILE = "marble_model.tflite"
        private const val LABELS_FILE = "labels.txt"
        private const val INPUT_SIZE = 224
    }
}