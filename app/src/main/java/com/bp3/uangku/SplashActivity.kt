package com.bp3.uangku

import android.R.attr.startOffset
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import android.view.animation.AnimationUtils
import android.view.animation.Animation

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        supportActionBar?.hide()
        window.statusBarColor = ContextCompat.getColor(this, R.color.main_tosca)
        val logo = findViewById<ImageView>(R.id.imgLogo)
        val title = findViewById<TextView>(R.id.tvTitle)

        val logoAnim = AnimationUtils.loadAnimation(this, R.anim.wipe_in_up)
        val titleAnim = AnimationUtils.loadAnimation(this, R.anim.fade_in)

        logo.startAnimation(logoAnim)

        title.visibility = View.INVISIBLE
        Handler(Looper.getMainLooper()).postDelayed({
            title.visibility = View.VISIBLE
            title.startAnimation(titleAnim)
        }, 500)

        // Setting Delay
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }, 3000)
    }
}