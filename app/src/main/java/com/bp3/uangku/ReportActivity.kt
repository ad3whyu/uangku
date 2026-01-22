package com.bp3.uangku

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.SimpleDateFormat
import java.util.*

class ReportActivity : AppCompatActivity() {

    // Views
    private lateinit var rvReport: RecyclerView
    private lateinit var btnReportExpense: Button
    private lateinit var btnReportIncome: Button
    private lateinit var tvDate: TextView
    private lateinit var fabAdd: FloatingActionButton // Variabel untuk FAB

    private lateinit var adapter: ReportAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)

        initViews()
        setupHeaderDate()
        setupRecyclerView()
        setupBottomNavigation()

        updateUI(isExpense = true)

        btnReportExpense.setOnClickListener { updateUI(isExpense = true) }
        btnReportIncome.setOnClickListener { updateUI(isExpense = false) }
    }

    override fun onResume() {
        super.onResume()
        val tosca = ContextCompat.getColor(this, R.color.main_tosca)
        val isExpenseMode = btnReportExpense.backgroundTintList?.defaultColor == tosca
        updateUI(isExpense = isExpenseMode)
    }

    private fun initViews() {
        rvReport = findViewById(R.id.rvReport)
        btnReportExpense = findViewById(R.id.btnReportExpense)
        btnReportIncome = findViewById(R.id.btnReportIncome)
        tvDate = findViewById(R.id.tvDate)

        try {
            fabAdd = findViewById(R.id.fabAdd) // Pastikan ID ini ada di XML
            fabAdd.setOnClickListener {
                startActivity(Intent(this, AddDataActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION))
            }
        } catch (e: Exception) {
        }
    }

    private fun setupHeaderDate() {
        val calendar = Calendar.getInstance()
        val localeID = Locale.forLanguageTag("id-ID")
        val dateFormat = SimpleDateFormat("EEEE,\nd MMMM yyyy", localeID)
        tvDate.text = dateFormat.format(calendar.time)
    }

    private fun setupRecyclerView() {
        adapter = ReportAdapter(emptyList())
        rvReport.layoutManager = LinearLayoutManager(this)
        rvReport.adapter = adapter
    }

    private fun updateUI(isExpense: Boolean) {
        val tosca = ContextCompat.getColor(this, R.color.main_tosca)
        val white = ContextCompat.getColor(this, R.color.white)

        // 1. UPDATE TOMBOL
        if (isExpense) {
            // Aktifkan Pengeluaran
            btnReportExpense.backgroundTintList = ColorStateList.valueOf(tosca)
            btnReportExpense.setTextColor(white)

            // Matikan Pemasukkan
            btnReportIncome.backgroundTintList = ColorStateList.valueOf(white)
            btnReportIncome.setTextColor(tosca)
        } else {
            // Aktifkan Pemasukkan
            btnReportIncome.backgroundTintList = ColorStateList.valueOf(tosca)
            btnReportIncome.setTextColor(white)

            // Matikan Pengeluaran
            btnReportExpense.backgroundTintList = ColorStateList.valueOf(white)
            btnReportExpense.setTextColor(tosca)
        }

        // 2. UPDATE LIST DATA
        val sourceList = if (isExpense) FakeData.listExpense else FakeData.listIncome
        val reportItems = mutableListOf<ReportListItem>()

        if (sourceList.isNotEmpty()) {
            // Header Judul
            val headerTitle = if (isExpense) "Riwayat Pengeluaran" else "Riwayat Pemasukkan"
            reportItems.add(ReportListItem.Header(headerTitle))

            // Map Data Item
            // Urutkan dari yang terbaru (dibalik)
            val sortedList = sourceList.reversed()

            for (item in sortedList) {
                reportItems.add(
                    ReportListItem.Item(
                        title = item.title,
                        amount = item.amount,
                        iconRes = item.iconRes,
                        colorInt = item.colorHex, // Warna Asli
                        isExpense = isExpense
                    )
                )
            }
        }

        adapter.updateData(reportItems)
    }

    private fun setupBottomNavigation() {
        findViewById<View>(R.id.btnMain).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_NO_ANIMATION
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
        findViewById<View>(R.id.btnPlanning).setOnClickListener {
            val intent = Intent(this, PlanningActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_NO_ANIMATION
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
        findViewById<View>(R.id.btnReport).setOnClickListener {
            // Do nothing (Sudah di halaman ini)
        }
        findViewById<View>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION))
        }
        findViewById<FloatingActionButton>(R.id.btnTambah).setOnClickListener { startActivity(Intent(this, AddDataActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)) }
    }
}