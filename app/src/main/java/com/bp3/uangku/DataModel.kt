package com.bp3.uangku

import android.graphics.Color

data class PlanningItem(
    var id: String,
    var title: String,
    var amount: String,
    var categoryType: String,
    var iconRes: Int,
    var colorHex: Int,
    var notes: String = ""
)

object FakeData {
    val listPlanning = mutableListOf<PlanningItem>()
    val listIncome = mutableListOf<PlanningItem>()
    val listExpense = mutableListOf<PlanningItem>()

    init {
        listIncome.add(PlanningItem("1", "Gaji", "Rp 3.000.000", "INCOME", R.drawable.ic_gaji, Color.parseColor("#4E75FB"), "Gaji bulan November"))
        listExpense.add(PlanningItem("2", "Transportasi", "Rp 150.000", "EXPENSE", R.drawable.ic_transportasi, Color.parseColor("#F35961"), "GOJEK"))
        listPlanning.add(PlanningItem("0", "Transportasi", "Rp 1.000.000", "PLANNING", R.drawable.ic_transportasi, Color.parseColor("#F35961"), "Bensin"))
        listExpense.add(PlanningItem("2", "Pendidikan", "Rp 500.000", "EXPENSE", R.drawable.ic_pendidikan, Color.parseColor("#FF7700"), "UKT"))
    }
}