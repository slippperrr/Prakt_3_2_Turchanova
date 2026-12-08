package com.example.mytv2

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class SignActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign)

        val email = findViewById<EditText>(R.id.email)
        val password = findViewById<EditText>(R.id.password)
        val login = findViewById<Button>(R.id.login)

        login.setOnClickListener {

            if (email.text.isNotEmpty() && password.text.isNotEmpty()) {

                startActivity(Intent(this, QuestsActivity::class.java))
                finish()

            } else {
                AlertDialog.Builder(this)
                    .setTitle("Ошибка")
                    .setMessage("Заполните все поля")
                    .setPositiveButton("OK", null)
                    .show()
            }
        }
    }
}
