package com.example.marbledefect.ui

import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.marbledefect.R
import java.io.File

class CameraFragment : Fragment(R.layout.fragment_camera) {

    private var pendingFile: File? = null

    private val takePictureLauncher =
        registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            val file = pendingFile
            if (success && file != null && file.length() > 0) {
                openResult(file.absolutePath)
            } else {
                file?.delete()
            }
        }

    private val galleryLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) copyFromGallery(uri)
        }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.btnCapture).setOnClickListener { takePhoto() }
        view.findViewById<View>(R.id.btnGallery).setOnClickListener {
            galleryLauncher.launch("image/*")
        }
    }

    private fun takePhoto() {
        try {
            val file = createImageFile()
            pendingFile = file
            val uri: Uri = FileProvider.getUriForFile(
                requireContext(),
                requireContext().packageName + ".fileprovider",
                file
            )
            takePictureLauncher.launch(uri)
        } catch (e: Exception) {
            Log.e("MarbleCamera", "Kamera açılamadı", e)
            Toast.makeText(requireContext(), R.string.photo_error, Toast.LENGTH_SHORT).show()
        }
    }

    private fun copyFromGallery(uri: Uri) {
        val file = createImageFile()
        try {
            requireContext().contentResolver.openInputStream(uri)?.use { input ->
                file.outputStream().use { output -> input.copyTo(output) }
            }
            openResult(file.absolutePath)
        } catch (e: Exception) {
            Log.e("MarbleCamera", "Galeriden kopyalanamadı", e)
            Toast.makeText(requireContext(), R.string.photo_error, Toast.LENGTH_SHORT).show()
        }
    }

    private fun createImageFile(): File {
        val dir = File(requireContext().filesDir, "images").apply { mkdirs() }
        return File(dir, "marble_${System.currentTimeMillis()}.jpg")
    }

    private fun openResult(path: String) {
        findNavController().navigate(
            R.id.resultFragment,
            bundleOf("imagePath" to path)
        )
    }
}