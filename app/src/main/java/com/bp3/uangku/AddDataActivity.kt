package com.bp3.uangku

import android.app.DatePickerDialog
import android.content.Intent
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import java.text.NumberFormat
import java.util.*

// Data Class untuk Item Spinner
data class CategoryItem(val name: String, val iconRes: Int, val colorHex: String)

class AddDataActivity : AppCompatActivity() {

    // Views
    private lateinit var etAmount: EditText
    private lateinit var spinnerCategory: Spinner
    private lateinit var tvDateValue: TextView
    private lateinit var layoutDate: View
    private lateinit var labelCategory: TextView
    private lateinit var etNote: EditText
    private lateinit var tvDate : TextView

    // Tombol Tab
    private lateinit var btnPlanning: Button
    private lateinit var btnIncome: Button
    private lateinit var btnExpense: Button

    // Calendar & Locale Fix
    private val calendar = Calendar.getInstance()
    private val localeID = Locale.forLanguageTag("id-ID")
    private val dateFormat = java.text.SimpleDateFormat("EEEE, d MMMM yyyy", localeID)

    private var selectedTabIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_data)

        initViews()
        setupTabs()
        setupCurrencyInput()
        setupDatePicker()

        updateTabUI(0)

        findViewById<View>(R.id.btnBack).setOnClickListener { finish() }

        findViewById<Button>(R.id.btnSave).setOnClickListener {
            saveToFakeData()
        }
        setupHeaderDate()
        setupBottomNavigation()
    }

    private fun initViews() {
        tvDate = findViewById(R.id.tvDate)
        etAmount = findViewById(R.id.etAmount)
        spinnerCategory = findViewById(R.id.spinnerCategory)
        tvDateValue = findViewById(R.id.tvDateValue)
        layoutDate = findViewById(R.id.layoutDate)
        labelCategory = findViewById(R.id.labelCategory)
        etNote = findViewById(R.id.etDesc)

        btnPlanning = findViewById(R.id.btnTabPlanning)
        btnIncome = findViewById(R.id.btnTabIncome)
        btnExpense = findViewById(R.id.btnTabExpense)
    }

    private fun saveToFakeData() {
        // 1. Ambil Data
        val amountString = etAmount.text.toString().replace(".", "").replace("Rp ", "")
        val selectedCategory = spinnerCategory.selectedItem as? CategoryItem
        val noteText = etNote.text.toString()

        // 2. Validasi
        if (amountString.isEmpty()) {
            Toast.makeText(this, "Isi jumlah uang dulu!", Toast.LENGTH_SHORT).show()
            return
        }
        if (selectedCategory == null || selectedCategory.iconRes == 0) {
            Toast.makeText(this, "Pilih kategori dulu!", Toast.LENGTH_SHORT).show()
            return
        }

        // 3. Tentukan Tipe
        val typeString = when (selectedTabIndex) {
            0 -> "PLANNING"
            1 -> "INCOME"
            else -> "EXPENSE"
        }

        // 4. Konversi Warna
        val colorInt = try {
            Color.parseColor(selectedCategory.colorHex)
        } catch (e: Exception) {
            Color.GRAY
        }

        // 5. Buat Item Baru
        val newItem = PlanningItem(
            id = System.currentTimeMillis().toString(),
            title = selectedCategory.name,
            amount = "Rp ${etAmount.text}",
            categoryType = typeString,
            iconRes = selectedCategory.iconRes,
            colorHex = colorInt,
            notes = noteText
        )

        // 6. Masukkan ke FakeData
        when (selectedTabIndex) {
            0 -> FakeData.listPlanning.add(newItem)
            1 -> FakeData.listIncome.add(newItem)
            2 -> FakeData.listExpense.add(newItem)
        }

        Toast.makeText(this, "Data Berhasil Disimpan!", Toast.LENGTH_SHORT).show()
        finish()
    }

    private fun setupTabs() {
        btnPlanning.setOnClickListener { updateTabUI(0) }
        btnIncome.setOnClickListener { updateTabUI(1) }
        btnExpense.setOnClickListener { updateTabUI(2) }
    }

    private fun updateTabUI(index: Int) {
        selectedTabIndex = index

        val tosca = ContextCompat.getColor(this, R.color.main_tosca)
        val white = ContextCompat.getColor(this, R.color.white)

        // Reset Style
        val inactiveBg = ColorStateList.valueOf(white)
        btnPlanning.backgroundTintList = inactiveBg; btnPlanning.setTextColor(tosca)
        btnIncome.backgroundTintList = inactiveBg; btnIncome.setTextColor(tosca)
        btnExpense.backgroundTintList = inactiveBg; btnExpense.setTextColor(tosca)

        // Set Active Style & Data
        when (index) {
            0 -> { // PLANNING
                btnPlanning.backgroundTintList = ColorStateList.valueOf(tosca)
                btnPlanning.setTextColor(white)
                labelCategory.text = "Kategori Planning"
                layoutDate.visibility = View.GONE

                val list = listOf(
                    CategoryItem("-- Pilih Kategori --", 0, "#FFFFFF"),
                    CategoryItem("Rumah", R.drawable.ic_rumah, "#4E75FB"),
                    CategoryItem("Transportasi", R.drawable.ic_transportasi, "#F35961"),
                    CategoryItem("Pendidikan", R.drawable.ic_pendidikan, "#FF7700"),
                    CategoryItem("Kesehatan", R.drawable.ic_kesehatan, "#9B3FF7"),
                    CategoryItem("Pribadi", R.drawable.ic_profile, "#197D6B") ,
                    CategoryItem("Lain-lain", R.drawable.ic_lain, "#28BF3C")
                )
                setupCustomSpinner(list)
            }
            1 -> { // INCOME
                btnIncome.backgroundTintList = ColorStateList.valueOf(tosca)
                btnIncome.setTextColor(white)
                labelCategory.text = "Sumber Pemasukkan"
                layoutDate.visibility = View.VISIBLE

                val list = listOf(
                    CategoryItem("-- Pilih Sumber --", 0, "#FFFFFF"),
                    CategoryItem("Gaji", R.drawable.ic_gaji, "#4E75FB"),
                    CategoryItem("Freelance", R.drawable.ic_freelance, "#F35961"),
                    CategoryItem("Lain-lain", R.drawable.ic_lain,"#9B3FF7"),
                    CategoryItem("Tabungan", R.drawable.ic_tabungan, "#197D6B") ,
                    CategoryItem("Bonus", R.drawable.ic_bonus, "#28BF3C")
                )
                setupCustomSpinner(list)
            }
            2 -> { // EXPENSE
                btnExpense.backgroundTintList = ColorStateList.valueOf(tosca)
                btnExpense.setTextColor(white)
                labelCategory.text = "Kategori Pengeluaran"
                layoutDate.visibility = View.VISIBLE

                val list = listOf(
                    CategoryItem("-- Pilih Kategori --", 0, "#FFFFFF"),
                    CategoryItem("Rumah", R.drawable.ic_rumah, "#4E75FB"),
                    CategoryItem("Transportasi", R.drawable.ic_transportasi, "#F35961"),
                    CategoryItem("Pendidikan", R.drawable.ic_pendidikan, "#FF7700"),
                    CategoryItem("Kesehatan", R.drawable.ic_kesehatan, "#9B3FF7"),
                    CategoryItem("Pribadi", R.drawable.ic_profile, "#197D6B") ,
                    CategoryItem("Lain-lain", R.drawable.ic_lain, "#28BF3C")
                )
                setupCustomSpinner(list)
            }
        }
    }

    private fun setupCustomSpinner(items: List<CategoryItem>) {
        val adapter = object : ArrayAdapter<CategoryItem>(this, 0, items) {
            override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
                return createView(position, convertView, parent)
            }
            override fun getDropDownView(position: Int, convertView: View?, parent: ViewGroup): View {
                return createView(position, convertView, parent)
            }
            fun createView(position: Int, recycledView: View?, parent: ViewGroup): View {
                val view = recycledView ?: LayoutInflater.from(context).inflate(R.layout.item_category_icon, parent, false)
                val item = getItem(position)
                if (item != null) {
                    val tvName = view.findViewById<TextView>(R.id.tvCategoryName)
                    val imgIcon = view.findViewById<ImageView>(R.id.imgIcon)
                    val cardIcon = view.findViewById<CardView>(R.id.cardIcon)

                    tvName.text = item.name
                    if (item.iconRes == 0) {
                        cardIcon.visibility = View.GONE
                    } else {
                        cardIcon.visibility = View.VISIBLE
                        imgIcon.setImageResource(item.iconRes)
                        try { cardIcon.setCardBackgroundColor(Color.parseColor(item.colorHex)) } catch (e: Exception) { cardIcon.setCardBackgroundColor(Color.GRAY) }
                    }
                }
                return view
            }
        }
        spinnerCategory.adapter = adapter
    }

    private fun setupCurrencyInput() {
        etAmount.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (s.toString().isNotEmpty()) {
                    etAmount.removeTextChangedListener(this)
                    try {
                        var originalString = s.toString().replace(".", "")
                        val longVal = originalString.toLong()
                        val numberFormat = NumberFormat.getNumberInstance(localeID) // Gunakan localeID yg sudah difix
                        etAmount.setText(numberFormat.format(longVal))
                        etAmount.setSelection(etAmount.text.length)
                    } catch (e: Exception) { e.printStackTrace() }
                    etAmount.addTextChangedListener(this)
                }
            }
        })
    }

    private fun setupDatePicker() {
        tvDateValue.text = dateFormat.format(calendar.time)
        findViewById<View>(R.id.btnPickDate).setOnClickListener {
            val datePickerDialog = DatePickerDialog(this, { _, year, month, day ->
                calendar.set(year, month, day)
                tvDateValue.text = dateFormat.format(calendar.time)
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH))
            datePickerDialog.show()
        }
    }
    private fun setupHeaderDate() {
        val calendar = Calendar.getInstance()
        val localeID = Locale.forLanguageTag("id-ID")
        val dateFormat = java.text.SimpleDateFormat("EEEE,\nd MMMM yyyy", localeID)
        tvDate.text = dateFormat.format(calendar.time)
    }
    private fun setupBottomNavigation() {
        findViewById<View>(R.id.btnMain)?.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NO_ANIMATION
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        findViewById<View>(R.id.btnProfile)?.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NO_ANIMATION
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        findViewById<View>(R.id.btnReport)?.setOnClickListener {
            val intent = Intent(this, ReportActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NO_ANIMATION
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        findViewById<View>(R.id.btnPlanning)?.setOnClickListener {
            val intent = Intent(this, PlanningActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NO_ANIMATION
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        findViewById<View>(R.id.btnNotif)?.setOnClickListener {
            startActivity(Intent(this, NotificationActivity::class.java))
        }
    }
}