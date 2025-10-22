package com.example.login2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.login)

        val et_username = findViewById<EditText>(R.id.et_username)
        val et_password = findViewById<EditText>(R.id.et_password)
        val btn_login = findViewById<Button>(R.id.btn_login)
        val tv_daftar = findViewById<TextView?>(R.id.tv_daftar) // kalau ada

        btn_login.setOnClickListener {
            Toast.makeText(this, "Login diklik", Toast.LENGTH_SHORT).show()
            val username = et_username.text.toString()
            val pindah = Intent(this, DashboardActivity::class.java)
            pindah.putExtra("nama", username)
            startActivity(pindah)
        }

        tv_daftar?.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
