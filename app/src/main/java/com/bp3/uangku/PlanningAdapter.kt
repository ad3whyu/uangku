package com.bp3.uangku

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class PlanningAdapter(
    private var listData: MutableList<PlanningItem>,
    private val onItemClick: (PlanningItem, Int) -> Unit
) : RecyclerView.Adapter<PlanningAdapter.PlanningViewHolder>() {

    class PlanningViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvTitle: TextView = itemView.findViewById(R.id.tvPlanningTitle)
        val tvAmount: TextView = itemView.findViewById(R.id.tvPlanningAmount)
        val imgIcon: ImageView = itemView.findViewById(R.id.imgPlanningIcon)
        val cardIcon: CardView = itemView.findViewById(R.id.cardPlanningIcon)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlanningViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_planning, parent, false)
        return PlanningViewHolder(view)
    }

    override fun onBindViewHolder(holder: PlanningViewHolder, position: Int) {
        val item = listData[position]

        // Set Teks
        holder.tvTitle.text = item.title
        holder.tvAmount.text = item.amount

        // Set Ikon
        holder.imgIcon.setImageResource(item.iconRes)

        // Set Warna Background Ikon
        holder.cardIcon.setCardBackgroundColor(item.colorHex)

        // Aksi Klik (Untuk Edit/Hapus)
        holder.itemView.setOnClickListener {
            onItemClick(item, position)
        }
    }

    override fun getItemCount() = listData.size

    fun updateList(newList: MutableList<PlanningItem>) {
        listData = newList
        notifyDataSetChanged()
    }
}