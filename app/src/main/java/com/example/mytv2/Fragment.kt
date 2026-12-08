
package com.example.mytv2

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class Fragment : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fragment)

        if (savedInstanceState == null) {

            val fragment = FragmMovie()

            fragment.arguments = Bundle().apply {
                putString("imdbID", intent.getStringExtra("imdbID"))
            }

            supportFragmentManager.beginTransaction()
                .replace(R.id.detailContainer, fragment)
                .commit()
        }
    }
}
