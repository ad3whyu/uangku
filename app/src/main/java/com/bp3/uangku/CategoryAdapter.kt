package com.bp3.uangku

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

class CategoryAdapter(
    private var listData: List<PlanningItem>
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    class CategoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvName: TextView = itemView.findViewById(R.id.tvCategoryName)
        val imgIcon: ImageView = itemView.findViewById(R.id.imgCategoryIcon)
        val cardIcon: CardView = itemView.findViewById(R.id.cardCategoryIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_category, parent, false)
        return CategoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val item = listData[position]

        holder.tvName.text = item.title
        holder.imgIcon.setImageResource(item.iconRes)
        holder.cardIcon.setCardBackgroundColor(item.colorHex)
        holder.imgIcon.setColorFilter(android.graphics.Color.WHITE)
    }

    override fun getItemCount() = listData.size

    fun updateList(newList: List<PlanningItem>) {
        listData = newList
        notifyDataSetChanged()
    }
}