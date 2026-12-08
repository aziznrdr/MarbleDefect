package com.example.marbledefect.ui

import android.graphics.BitmapFactory
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.marbledefect.R
import com.example.marbledefect.util.defectDisplayName
import java.io.File

class ResultFragment : Fragment(R.layout.fragment_result) {

    private val viewModel: ResultViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val imageView = view.findViewById<ImageView>(R.id.imgResult)
        val txtDefect = view.findViewById<TextView>(R.id.txtDefect)
        val txtConfidence = view.findViewById<TextView>(R.id.txtConfidence)
        val txtGrade = view.findViewById<TextView>(R.id.txtGrade)

        view.findViewById<View>(R.id.btnBackHome).setOnClickListener {
            findNavController().popBackStack(R.id.homeFragment, false)
        }

        val path = arguments?.getString("imagePath")
        if (path == null || !File(path).exists()) {
            txtDefect.setText(R.string.result_placeholder)
            return
        }

        val options = BitmapFactory.Options().apply { inSampleSize = 4 }
        imageView.setImageBitmap(BitmapFactory.decodeFile(path, options))

        viewModel.result.observe(viewLifecycleOwner) { r ->
            txtDefect.text = getString(R.string.result_defect, defectDisplayName(r.defectType))
            txtConfidence.text = getString(R.string.result_confidence, 0, (r.confidence * 100).toInt())
            txtGrade.text = getString(R.string.result_grade, r.grade)
        }

        viewModel.analyze(path)
    }
}