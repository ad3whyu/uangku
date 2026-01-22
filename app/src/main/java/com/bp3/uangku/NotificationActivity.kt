package com.bp3.uangku

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class NotificationActivity : AppCompatActivity() {

    private lateinit var adapter: NotificationAdapter
    private lateinit var rvNotification: RecyclerView
    private lateinit var tvEmptyState: TextView

    // Data Dummy
    private val notifList = mutableListOf(
        "Budget Transportasi tersisa Rp 850.000",
        "Pemasukan dari Gaji Rp 8.000.000",
        "Jangan lupa catat pengeluaran hari ini!"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notification)

        initViews()
        setupRecyclerView()

        findViewById<View>(R.id.btnBack).setOnClickListener {
            finish()
        }
        setupHeaderDate()
    }

    private fun initViews() {
        rvNotification = findViewById(R.id.rvNotification)
        tvEmptyState = findViewById(R.id.tvEmptyState)
    }

    private fun setupRecyclerView() {
        adapter = NotificationAdapter(notifList) { position ->
            deleteItem(position)
        }
        rvNotification.layoutManager = LinearLayoutManager(this)
        rvNotification.adapter = adapter

        checkEmptyState()
    }

    private fun deleteItem(position: Int) {
        // 1. Hapus dari list
        notifList.removeAt(position)
        // 2. Beritahu adapter (Animasi hapus)
        adapter.notifyItemRemoved(position)
        // 3. Rapikan urutan index adapter
        adapter.notifyItemRangeChanged(position, notifList.size)

        // 4. Cek apakah list jadi kosong?
        checkEmptyState()
    }

    private fun checkEmptyState() {
        if (notifList.isEmpty()) {
            rvNotification.visibility = View.GONE
            tvEmptyState.visibility = View.VISIBLE
        } else {
            rvNotification.visibility = View.VISIBLE
            tvEmptyState.visibility = View.GONE
        }
    }
    private fun setupHeaderDate() {
        val tvDate = findViewById<TextView>(R.id.tvDate)

        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("EEEE,\nd MMMM yyyy", Locale("id", "ID"))

        tvDate.text = dateFormat.format(calendar.time)
    }

}