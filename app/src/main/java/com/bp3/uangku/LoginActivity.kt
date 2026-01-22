package com.bp3.uangku

import android.app.Dialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvSignUp = findViewById<TextView>(R.id.tvSignUp)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)

        // Pindah ke Halaman Register
        tvSignUp.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }

        btnLogin.setOnClickListener {
            val emailInput = etEmail.text.toString().trim()
            val passwordInput = etPassword.text.toString().trim()

            val validEmail = "adewahyu@gmail.com"
            val validPassword = "123456"

            if (emailInput.isEmpty() || passwordInput.isEmpty()) {
                Toast.makeText(this, "Mohon isi email dan password", Toast.LENGTH_SHORT).show()
            } else {
                if (emailInput == validEmail && passwordInput == validPassword) {
                    val name = "Ade Wahyu"

                    val session = SessionManager(this)
                    session.createLoginSession(name, validEmail)
                    showSuccessDialog()
                } else {
                    showGagalDialog()
                }
            }
        }

    }
    private fun showSuccessDialog() {
        val dialog = Dialog(this, R.style.RoundedDialogTheme)
        dialog.setContentView(R.layout.login_success)
        dialog.findViewById<Button>(R.id.btnBackDialog).setOnClickListener {
            dialog.dismiss()
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
        dialog.show()
    }
    private fun showGagalDialog() {
        val dialog = Dialog(this, R.style.RoundedDialogTheme)
        dialog.setContentView(R.layout.dialog_gagal)
        dialog.findViewById<Button>(R.id.btnBackDialog).setOnClickListener {
            dialog.dismiss()
        }
        dialog.show()
    }
}