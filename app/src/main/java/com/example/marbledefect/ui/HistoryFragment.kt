package com.example.marbledefect.ui

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.marbledefect.R
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class HistoryFragment : Fragment(R.layout.fragment_history) {

    private val viewModel: HistoryViewModel by viewModels()

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerHistory)
        val txtEmpty = view.findViewById<View>(R.id.txtEmpty)

        val adapter = HistoryAdapter { analysis ->
            MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.history_delete_title)
                .setMessage(R.string.history_delete_message)
                .setPositiveButton(R.string.history_delete_confirm) { _, _ ->
                    viewModel.delete(analysis)
                }
                .setNegativeButton(R.string.history_delete_cancel, null)
                .show()
        }

        recycler.layoutManager = LinearLayoutManager(requireContext())
        recycler.adapter = adapter

        viewModel.analyses.observe(viewLifecycleOwner) { list ->
            adapter.submitList(list)
            txtEmpty.visibility = if (list.isEmpty()) View.VISIBLE else View.GONE
        }
    }
}