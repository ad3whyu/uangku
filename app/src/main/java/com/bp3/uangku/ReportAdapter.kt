package com.bp3.uangku

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

// Model Data untuk Adapter Report
sealed class ReportListItem {
    data class Header(val title: String) : ReportListItem()
    data class Item(
        val title: String,
        val amount: String,
        val iconRes: Int,
        val colorInt: Int, // Menerima Warna Asli (Hex)
        val isExpense: Boolean
    ) : ReportListItem()
}

class ReportAdapter(private var list: List<ReportListItem>) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TYPE_HEADER = 0
        const val TYPE_ITEM = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (list[position]) {
            is ReportListItem.Header -> TYPE_HEADER
            is ReportListItem.Item -> TYPE_ITEM
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_HEADER) {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_report_header, parent, false)
            HeaderViewHolder(view)
        } else {
            // Pastikan layout item_transaction.xml kamu sudah benar ID-nya
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_transaction, parent, false)
            ItemViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = list[position]
        if (holder is HeaderViewHolder && item is ReportListItem.Header) {
            holder.bind(item)
        } else if (holder is ItemViewHolder && item is ReportListItem.Item) {
            holder.bind(item)
        }
    }

    override fun getItemCount(): Int = list.size

    fun updateData(newList: List<ReportListItem>) {
        list = newList
        notifyDataSetChanged()
    }

    class HeaderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvHeader: TextView = itemView.findViewById(R.id.tvDateHeader)
        fun bind(data: ReportListItem.Header) {
            tvHeader.text = data.title
        }
    }

    class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvTitle: TextView = itemView.findViewById(R.id.tvCategoryNameItem)
        private val tvAmount: TextView = itemView.findViewById(R.id.tvAmountItem)
        private val imgIcon: ImageView = itemView.findViewById(R.id.imgIconItem)
        private val cardIcon: CardView = itemView.findViewById(R.id.cardIconItem)
        private val tvDateItem: TextView = itemView.findViewById(R.id.tvDateItem)

        fun bind(data: ReportListItem.Item) {
            tvTitle.text = data.title
            tvAmount.text = data.amount

            imgIcon.setImageResource(data.iconRes)
            cardIcon.setCardBackgroundColor(data.colorInt)
            imgIcon.setColorFilter(Color.WHITE)

            tvDateItem.visibility = View.GONE

            if (data.isExpense) {
                tvAmount.setTextColor(Color.parseColor("#F44336")) // Merah
            } else {
                tvAmount.setTextColor(Color.parseColor("#4CAF50")) // Hijau
            }
        }
    }
}