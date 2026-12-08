package com.example.mytv2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class QuestsActivity : AppCompatActivity() {

    lateinit var adapter: MovieAdapter
    val genres = listOf("Action", "Comedy", "Drama", "Horror")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quests)

        OmdbApi.initialize(applicationContext)

        val recycler = findViewById<RecyclerView>(R.id.recyclers)
        val menu = findViewById<LinearLayout>(R.id.channelMenu)
        val search = findViewById<EditText>(R.id.searchText)

        adapter = MovieAdapter(this, ArrayList()) { movie ->

            val intent = Intent(this, Fragment::class.java)
            intent.putExtra("imdbID", movie.imdbID)
            startActivity(intent)

        }

        recycler.layoutManager = GridLayoutManager(this, 3)
        recycler.adapter = adapter

        // Создание кнопок жанров
        for (genre in genres) {

            val button = Button(this)

            button.text = genre
            button.isAllCaps = false

            button.setOnClickListener {
                loadGenre(genre)
            }

            menu.addView(button)
        }

        // Поиск фильма
        search.setOnEditorActionListener { _, _, _ ->

            val text = search.text.toString()

            if (text.isNotEmpty()) {
                searchMovies(text)
            }

            true
        }

        loadGenre("Action")
    }

    fun loadGenre(genre: String) {
        OmdbApi.getMoviesByGenre(genre) { movies ->
            adapter.update(movies)
        }
    }

    fun searchMovies(title: String) {
        OmdbApi.searchByTitle(title, "") { movies ->
            adapter.update(movies)
        }
    }
}
