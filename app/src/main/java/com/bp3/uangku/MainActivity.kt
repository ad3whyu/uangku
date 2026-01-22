package com.bp3.uangku

import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.NumberFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    // Views
    private lateinit var tvDate: TextView
    private lateinit var tvCardTitle: TextView
    private lateinit var tvCardAmount: TextView
    private lateinit var btnExpense: Button
    private lateinit var btnIncome: Button
    private lateinit var tvName: TextView

    // Label
    private lateinit var labelCat: TextView      // Judul List Atas
    private lateinit var labelMonthly: TextView  // Judul "Bulan Ini"

    // Views Budget Bar
    private lateinit var tvBudgetValue: TextView
    private lateinit var tvUsedValue: TextView
    private lateinit var pbUsed: ProgressBar


    // Layouts
    private lateinit var budgetBarsContainer: LinearLayout
    private lateinit var layoutIncomeChart: CardView

    // Lists
    private lateinit var rvCategories: RecyclerView
    private lateinit var rvMonthly: RecyclerView // <-- INI YANG AKAN KITA SEMBUNYIKAN

    // Adapters
    private lateinit var adapterCategories: CategoryAdapter
    private lateinit var adapterMonthly: MonthlyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupHeaderDate()
        setupRecyclerViews()
        setupBottomNavigation()

        // Default: Mode Pengeluaran
        updateUI(isExpense = true)

        btnExpense.setOnClickListener { updateUI(isExpense = true) }
        btnIncome.setOnClickListener { updateUI(isExpense = false) }

        tvName = findViewById(R.id.tvName) // Pastikan ID di XML adalah tvName

        // --- AMBIL NAMA DARI SESSION ---
        val session = SessionManager(this)
        val namaUser = session.getUserName()

        // --- TEMPEL KE TEXTVIEW ---
        tvName.text = "$namaUser"
    }

    override fun onResume() {
        super.onResume()
        // Cek warna tombol
        val tosca = ContextCompat.getColor(this, R.color.main_tosca)
        val isExpenseMode = btnExpense.backgroundTintList?.defaultColor == tosca
        updateUI(isExpense = isExpenseMode)
    }

    private fun initViews() {
        tvDate = findViewById(R.id.tvDate)
        tvCardTitle = findViewById(R.id.tvCardTitle)
        tvCardAmount = findViewById(R.id.tvCardAmount)
        btnExpense = findViewById(R.id.btnExpense)
        btnIncome = findViewById(R.id.btnIncome)

        labelCat = findViewById(R.id.labelCat)
        labelMonthly = findViewById(R.id.labelMonthly)

        tvBudgetValue = findViewById(R.id.tvBudgetValue)
        tvUsedValue = findViewById(R.id.tvUsedValue)
        pbUsed = findViewById(R.id.pbUsed)

        budgetBarsContainer = findViewById(R.id.budgetBarsContainer)
        layoutIncomeChart = findViewById(R.id.layoutIncomeChart)
        rvCategories = findViewById(R.id.rvCategories)
        rvMonthly = findViewById(R.id.rvMonthly)
    }

    private fun setupHeaderDate() {
        val calendar = Calendar.getInstance()
        val localeID = Locale.forLanguageTag("id-ID")
        val dateFormat = java.text.SimpleDateFormat("EEEE,\nd MMMM yyyy", localeID)
        tvDate.text = dateFormat.format(calendar.time)
    }

    private fun setupRecyclerViews() {
        adapterCategories = CategoryAdapter(emptyList())
        rvCategories.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvCategories.adapter = adapterCategories

        adapterMonthly = MonthlyAdapter(emptyList())
        rvMonthly.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvMonthly.adapter = adapterMonthly
    }

    private fun updateUI(isExpense: Boolean) {
        val tosca = ContextCompat.getColor(this, R.color.main_tosca)
        val white = ContextCompat.getColor(this, R.color.white)

        // Logika Saldo
        var totalExpense = 0L
        var totalIncome = 0L
        for (item in FakeData.listExpense) { totalExpense += parseRupiah(item.amount) }
        for (item in FakeData.listIncome) { totalIncome += parseRupiah(item.amount) }

        if (isExpense) {
            // === MODE PENGELUARAN ===

            // 1. Tombol
            btnExpense.backgroundTintList = ColorStateList.valueOf(tosca)
            btnExpense.setTextColor(white)
            btnIncome.backgroundTintList = ColorStateList.valueOf(white)
            btnIncome.setTextColor(tosca)

            // 2. Judul & Kartu
            tvCardTitle.text = "Sisa Anggaran Bulan Ini"
            labelCat.text = "Pengeluaran Teratas"
            budgetBarsContainer.visibility = View.VISIBLE
            layoutIncomeChart.visibility = View.GONE

            // 3. TAMPILKAN Bagian Bawah
            labelMonthly.visibility = View.VISIBLE
            rvMonthly.visibility = View.VISIBLE

            // 4. Hitung Sisa
            val sisa = totalIncome - totalExpense
            tvCardAmount.text = formatRupiah(sisa)

            tvBudgetValue.text = formatRupiah(totalIncome)
            tvUsedValue.text = formatRupiah(totalExpense)
            if (totalIncome > 0) {
                val percentage = (totalExpense.toDouble() / totalIncome.toDouble() * 100).toInt()
                pbUsed.progress = percentage
            } else {
                pbUsed.progress = 0
            }

            // 5. Update List
            adapterCategories.updateList(FakeData.listExpense)

            val monthlyData = FakeData.listExpense.map { item ->
                MonthlyItem(
                    title = item.title,
                    subtitle = if (item.notes.isNotEmpty()) item.notes else "Pengeluaran Rutin",
                    spentText = item.amount,
                    totalText = "/ budget",
                    progress = (30..70).random(),
                    colorInt = item.colorHex,
                    iconRes = item.iconRes
                )
            }
            adapterMonthly = MonthlyAdapter(monthlyData)
            rvMonthly.adapter = adapterMonthly

        } else {
            // === MODE PEMASUKKAN ===

            // 1. Tombol
            btnIncome.backgroundTintList = ColorStateList.valueOf(tosca)
            btnIncome.setTextColor(white)
            btnExpense.backgroundTintList = ColorStateList.valueOf(white)
            btnExpense.setTextColor(tosca)

            // 2. Judul & Kartu
            tvCardTitle.text = "Total Income"
            labelCat.text = "Sumber Pemasukkan"
            budgetBarsContainer.visibility = View.GONE
            layoutIncomeChart.visibility = View.VISIBLE

            // 3. SEMBUNYIKAN Bagian Bawah
            labelMonthly.visibility = View.GONE
            rvMonthly.visibility = View.GONE // <--- PENTING: List Bawah HILANG TOTAL

            // 4. Hitung Total
            tvCardAmount.text = formatRupiah(totalIncome)

            // 5. Update List Atas (Kategori)
            adapterCategories.updateList(FakeData.listIncome)

            adapterMonthly = MonthlyAdapter(emptyList())
            rvMonthly.adapter = adapterMonthly
        }
    }

    private fun parseRupiah(value: String): Long {
        return try {
            value.replace("Rp", "").replace(".", "").replace(" ", "").trim().toLong()
        } catch (e: Exception) { 0L }
    }

    private fun formatRupiah(number: Long): String {
        val localeID = Locale.forLanguageTag("id-ID")
        val format = NumberFormat.getCurrencyInstance(localeID)
        format.maximumFractionDigits = 0
        return format.format(number)
    }

    private fun setupBottomNavigation() {
        findViewById<View>(R.id.btnMain).setOnClickListener { }
        findViewById<View>(R.id.btnPlanning).setOnClickListener { startActivity(Intent(this, PlanningActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)) }
        findViewById<View>(R.id.btnReport).setOnClickListener { startActivity(Intent(this, ReportActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)) }
        findViewById<View>(R.id.btnProfile).setOnClickListener { startActivity(Intent(this, ProfileActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)) }
        findViewById<FloatingActionButton>(R.id.btnTambah).setOnClickListener { startActivity(Intent(this, AddDataActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)) }
        findViewById<View>(R.id.btnNotif).setOnClickListener { startActivity(Intent(this, NotificationActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)) }
    }
}