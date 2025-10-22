package com.example.login2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)
        val tv_ucapan: TextView = findViewById<TextView>(R.id.tv_ucapan)
        val username = intent.getStringExtra("nama")
        tv_ucapan.text = "Selamat Datang! $username"

        val btnBukaWeb = findViewById<Button>(R.id.btn_buka_web)
        btnBukaWeb.setOnClickListener {
            val url = "https://amikom.ac.id"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}