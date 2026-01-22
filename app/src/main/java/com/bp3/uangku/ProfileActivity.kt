package com.bp3.uangku

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class ProfileActivity : AppCompatActivity() {

    // Deklarasi Variabel TextView untuk Nama & Email
    private lateinit var tvProfileName: TextView
    private lateinit var tvProfileEmail: TextView

    // Deklarasi SessionManager
    private lateinit var session: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // 1. Inisialisasi SessionManager
        session = SessionManager(this)

        // 2. Kenalkan ID dari XML
        // PASTIKAN di activity_profile.xml kamu ada TextView dengan ID: tvProfileName dan tvProfileEmail
        // Jika ID-nya beda, sesuaikan di sini (misal: R.id.tvName, R.id.tvEmail)
        tvProfileName = findViewById(R.id.tvProfileName)
        tvProfileEmail = findViewById(R.id.tvProfileEmail)

        // 3. Ambil Data dari Session & Tampilkan
        val name = session.getUserName()
        val email = session.getUserEmail()

        tvProfileName.text = name
        tvProfileEmail.text = email

        // Tombol Back (Kiri Atas)
        findViewById<View>(R.id.btnBack).setOnClickListener {
            finish()
        }

        // Tombol Logout (UPDATE LOGIC)
        findViewById<View>(R.id.btnLogout).setOnClickListener {
            // A. Hapus Data Session
            session.logout()

            // B. Pindah ke Login & Hapus Riwayat Activity (Biar gak bisa di-back)
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish() // Tutup ProfileActivity

            Toast.makeText(this, "Logout Berhasil", Toast.LENGTH_SHORT).show()
        }

        setupBottomNavigation()
        setupHeaderDate()
    }

    private fun setupBottomNavigation() {
        findViewById<View>(R.id.btnMain).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_REORDER_TO_FRONT or Intent.FLAG_ACTIVITY_NO_ANIMATION
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        findViewById<View>(R.id.btnProfile).setOnClickListener {
            // Do nothing
        }

        findViewById<View>(R.id.btnReport).setOnClickListener {
            val intent = Intent(this, ReportActivity::class.java)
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

        findViewById<View>(R.id.btnNotif).setOnClickListener {
            val intent = Intent(this, NotificationActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NO_ANIMATION
            startActivity(intent)
            overridePendingTransition(0, 0)
        }
        findViewById<FloatingActionButton>(R.id.btnTambah).setOnClickListener { startActivity(Intent(this, AddDataActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)) }
    }

    private fun setupHeaderDate() {
        val tvDate = findViewById<TextView>(R.id.tvDate)
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("EEEE,\nd MMMM yyyy", Locale("id", "ID"))
        tvDate.text = dateFormat.format(calendar.time)
    }
}