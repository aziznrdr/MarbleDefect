package com.example.marbledefect.ui

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.core.content.ContextCompat
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.marbledefect.R
import java.io.File

class CameraFragment : Fragment(R.layout.fragment_camera) {

    private var imageCapture: ImageCapture? = null

    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
            if (granted) {
                startCamera()
            } else {
                Toast.makeText(
                    requireContext(),
                    R.string.camera_permission_denied,
                    Toast.LENGTH_LONG
                ).show()
            }
        }

    private val galleryLauncher =
        registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            if (uri != null) {
                copyFromGallery(uri)
            }
        }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.btnCapture).setOnClickListener { takePhoto() }

        view.findViewById<View>(R.id.btnGallery).setOnClickListener {
            galleryLauncher.launch("image/*")
        }

        if (hasCameraPermission()) {
            startCamera()
        } else {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private fun hasCameraPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            requireContext(),
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun startCamera() {
        val providerFuture = ProcessCameraProvider.getInstance(requireContext())
        providerFuture.addListener({
            try {
                val provider = providerFuture.get()
                val previewView = requireView().findViewById<PreviewView>(R.id.previewView)

                val preview = Preview.Builder().build().also {
                    it.setSurfaceProvider(previewView.surfaceProvider)
                }
                imageCapture = ImageCapture.Builder().build()

                provider.unbindAll()
                provider.bindToLifecycle(
                    viewLifecycleOwner,
                    CameraSelector.DEFAULT_BACK_CAMERA,
                    preview,
                    imageCapture
                )
            } catch (e: Exception) {
                imageCapture = null
                Log.e("MarbleCamera", "Kamera başlatılamadı", e)
            }
        }, ContextCompat.getMainExecutor(requireContext()))
    }

    private fun takePhoto() {
        val capture = imageCapture
        if (capture == null) {
            Toast.makeText(requireContext(), R.string.photo_error, Toast.LENGTH_SHORT).show()
            return
        }
        val file = createImageFile()
        val options = ImageCapture.OutputFileOptions.Builder(file).build()

        capture.takePicture(
            options,
            ContextCompat.getMainExecutor(requireContext()),
            object : ImageCapture.OnImageSavedCallback {
                override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                    openResult(file.absolutePath)
                }

                override fun onError(exception: ImageCaptureException) {
                    Log.e("MarbleCamera", "Fotoğraf çekilemedi", exception)
                    Toast.makeText(requireContext(), R.string.photo_error, Toast.LENGTH_SHORT)
                        .show()
                }
            }
        )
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