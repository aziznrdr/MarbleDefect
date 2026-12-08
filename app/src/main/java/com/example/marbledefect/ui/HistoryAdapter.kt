package com.example.marbledefect.ui

import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.marbledefect.R
import com.example.marbledefect.data.Analysis
import com.example.marbledefect.util.defectDisplayName
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class HistoryAdapter(
    private val onLongClick: (Analysis) -> Unit
) : ListAdapter<Analysis, HistoryAdapter.ViewHolder>(Diff) {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val img: ImageView = view.findViewById(R.id.imgThumb)
        val title: TextView = view.findViewById(R.id.txtTitle)
        val subtitle: TextView = view.findViewById(R.id.txtSubtitle)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_analysis, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        val context = holder.itemView.context

        holder.title.text = defectDisplayName(item.defectType)

        val date = SimpleDateFormat("dd.MM.yyyy HH:mm", Locale("tr"))
            .format(Date(item.createdAt))
        holder.subtitle.text = context.getString(
            R.string.history_item_subtitle,
            (item.confidence * 100).toInt(),
            item.grade,
            date
        )

        val options = BitmapFactory.Options().apply { inSampleSize = 16 }
        holder.img.setImageBitmap(BitmapFactory.decodeFile(item.imagePath, options))

        holder.itemView.setOnLongClickListener {
            onLongClick(item)
            true
        }
    }

    object Diff : DiffUtil.ItemCallback<Analysis>() {
        override fun areItemsTheSame(a: Analysis, b: Analysis) = a.id == b.id
        override fun areContentsTheSame(a: Analysis, b: Analysis) = a == b
    }
}