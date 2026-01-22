package com.bp3.uangku

import android.content.res.ColorStateList
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView

data class MonthlyItem(
    val title: String,
    val subtitle: String,
    val spentText: String,
    val totalText: String,
    val progress: Int,
    val colorInt: Int,
    val iconRes: Int
)

class MonthlyAdapter(private val list: List<MonthlyItem>) :
    RecyclerView.Adapter<MonthlyAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tvMonthlyTitle)
        val subtitle: TextView = view.findViewById(R.id.tvMonthlySubtitle)
        val spent: TextView = view.findViewById(R.id.tvSpent)
        val total: TextView = view.findViewById(R.id.tvTotal)
        val progressBar: ProgressBar = view.findViewById(R.id.pbMonthly)
        val iconBg: CardView = view.findViewById(R.id.cardIconBg)
        val icon: ImageView = view.findViewById(R.id.imgMonthlyIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_monthly, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.title.text = item.title
        holder.subtitle.text = item.subtitle
        holder.spent.text = item.spentText
        holder.total.text = item.totalText
        holder.icon.setImageResource(item.iconRes)

        // Set Warna Background Icon
        holder.iconBg.setCardBackgroundColor(item.colorInt)

        // Set Progress & Warna Bar
        holder.progressBar.progress = item.progress
        holder.progressBar.progressTintList = ColorStateList.valueOf(item.colorInt)

        holder.icon.setColorFilter(Color.WHITE)
    }

    override fun getItemCount(): Int = list.size
}