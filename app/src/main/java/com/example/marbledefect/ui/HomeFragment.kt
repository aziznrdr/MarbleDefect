package com.example.marbledefect.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.marbledefect.R

class HomeFragment : Fragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.btnNewAnalysis).setOnClickListener {
            findNavController().navigate(R.id.cameraFragment)
        }

        view.findViewById<View>(R.id.btnHistory).setOnClickListener {
            findNavController().navigate(R.id.historyFragment)
        }
    }
}