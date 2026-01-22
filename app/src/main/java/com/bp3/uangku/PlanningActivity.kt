package com.bp3.uangku

import android.app.AlertDialog
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.SimpleDateFormat
import java.util.*

class PlanningActivity : AppCompatActivity() {

    // --- VARIABEL VIEW ---
    private lateinit var adapter: PlanningAdapter
    private lateinit var rvPlanning: RecyclerView

    // Tab Buttons
    private lateinit var btnTabPlanning: Button
    private lateinit var btnTabIncome: Button
    private lateinit var btnTabExpense: Button

    // Header
    private lateinit var tvDate: TextView

    // Status Tab Aktif (0=Planning, 1=Income, 2=Expense)
    private var currentTab = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_planning)

        initViews()
        setupHeaderDate()

        adapter = PlanningAdapter(mutableListOf()) { item, position ->
            showEditDialog(item, position)
        }
        rvPlanning.layoutManager = LinearLayoutManager(this)
        rvPlanning.adapter = adapter

        btnTabPlanning.setOnClickListener { switchTab(0) }
        btnTabIncome.setOnClickListener { switchTab(1) }
        btnTabExpense.setOnClickListener { switchTab(2) }

        setupBottomNavigation()
    }

    override fun onResume() {
        super.onResume()
        switchTab(currentTab)
    }

    private fun initViews() {
        rvPlanning = findViewById(R.id.rvPlanning)

        btnTabPlanning = findViewById(R.id.btnTabPlanning)
        btnTabIncome = findViewById(R.id.btnTabIncome)
        btnTabExpense = findViewById(R.id.btnTabExpense)

        tvDate = findViewById(R.id.tvDate)
    }

    private fun setupHeaderDate() {
        val calendar = Calendar.getInstance()
        val localeID = Locale.forLanguageTag("id-ID")
        val dateFormat = SimpleDateFormat("EEEE,\nd MMMM yyyy", localeID)
        tvDate.text = dateFormat.format(calendar.time)
    }

    private fun switchTab(index: Int) {
        currentTab = index
        updateTabUI(index)

        val dataToShow = when (index) {
            0 -> FakeData.listPlanning
            1 -> FakeData.listIncome
            else -> FakeData.listExpense
        }
        adapter.updateList(dataToShow)
    }

    private fun updateTabUI(index: Int) {
        val tosca = ContextCompat.getColor(this, R.color.main_tosca)
        val white = ContextCompat.getColor(this, R.color.white)

        val inactiveBg = ColorStateList.valueOf(white)
        val activeBg = ColorStateList.valueOf(tosca)

        btnTabPlanning.backgroundTintList = inactiveBg
        btnTabPlanning.setTextColor(tosca)

        btnTabIncome.backgroundTintList = inactiveBg
        btnTabIncome.setTextColor(tosca)

        btnTabExpense.backgroundTintList = inactiveBg
        btnTabExpense.setTextColor(tosca)

        when (index) {
            0 -> {
                btnTabPlanning.backgroundTintList = activeBg
                btnTabPlanning.setTextColor(white)
            }
            1 -> {
                btnTabIncome.backgroundTintList = activeBg
                btnTabIncome.setTextColor(white)
            }
            2 -> {
                btnTabExpense.backgroundTintList = activeBg
                btnTabExpense.setTextColor(white)
            }
        }
    }

    private fun showEditDialog(item: PlanningItem, position: Int) {
        val builder = AlertDialog.Builder(this)
        val view = LayoutInflater.from(this).inflate(R.layout.dialog_input_planning, null)

        val etTitle = view.findViewById<EditText>(R.id.etTitle)
        val etAmount = view.findViewById<EditText>(R.id.etAmount)

        etTitle.setText(item.title)
        etAmount.setText(item.amount)

        builder.setView(view)
        builder.setTitle("Edit Data")

        builder.setPositiveButton("Simpan") { _, _ ->
            val newTitle = etTitle.text.toString()
            val newAmount = etAmount.text.toString()

            if (newTitle.isNotEmpty() && newAmount.isNotEmpty()) {
                item.title = newTitle
                item.amount = newAmount
                adapter.notifyItemChanged(position)
                Toast.makeText(this, "Data Berhasil Diubah", Toast.LENGTH_SHORT).show()
            }
        }
        builder.setNegativeButton("Batal") { dialog, _ -> dialog.dismiss() }
        builder.setNeutralButton("Hapus") { _, _ ->
            val activeList = when (currentTab) {
                0 -> FakeData.listPlanning
                1 -> FakeData.listIncome
                else -> FakeData.listExpense
            }
            if (position < activeList.size) {
                activeList.removeAt(position)
                adapter.notifyItemRemoved(position)
                adapter.notifyItemRangeChanged(position, activeList.size)
                Toast.makeText(this, "Data Dihapus", Toast.LENGTH_SHORT).show()
            }
        }
        builder.create().show()
    }

    private fun setupBottomNavigation() {
        // Navigasi Bawah
        findViewById<View>(R.id.btnMain).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            // JANGAN PAKE CLEAR_TOP, GANTI JADI INI:
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_NO_ANIMATION
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
        findViewById<View>(R.id.btnPlanning).setOnClickListener {
            // Do nothing
        }
        findViewById<View>(R.id.btnReport).setOnClickListener {
            startActivity(Intent(this, ReportActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION))
        }
        findViewById<View>(R.id.btnProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION))
        }

        findViewById<FloatingActionButton>(R.id.fabAdd).setOnClickListener {
            startActivity(Intent(this, AddDataActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION))
        }

        findViewById<View>(R.id.btnNotif).setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION))
        }
    }
}