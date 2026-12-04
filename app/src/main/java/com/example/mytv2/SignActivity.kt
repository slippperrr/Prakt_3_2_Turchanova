package com.example.mytv2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley

class SignActivity : AppCompatActivity() {

    private val apiKey = "ТВОЙ_КЛЮЧ_OMDB"

    private lateinit var recycler: RecyclerView
    private lateinit var adapter: MovieAdapter
    private val movies = ArrayList<Movie>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_channels)

        recycler = findViewById(R.id.recyclers)

        recycler.layoutManager = GridLayoutManager(this, 4)

        adapter = MovieAdapter(movies) { movie ->
            val fragment = MovieDetailsFragment.newInstance(movie.imdbID)

            supportFragmentManager.beginTransaction()
                .replace(android.R.id.content, fragment)
                .addToBackStack(null)
                .commit()
        }

        recycler.adapter = adapter

        findViewById<Button>(R.id.action).setOnClickListener {
            loadMovies("avengers")
        }

        findViewById<Button>(R.id.comedy).setOnClickListener {
            loadMovies("comedy")
        }

        findViewById<Button>(R.id.fantasy).setOnClickListener {
            loadMovies("space")
        }

        findViewById<Button>(R.id.drama).setOnClickListener {
            loadMovies("drama")
        }

        val search = findViewById<EditText>(R.id.search)

        findViewById<Button>(R.id.search_button).setOnClickListener {
            val title = search.text.toString()

            if (title.isNotEmpty()) {
                loadMovies(title)
            } else {
                Toast.makeText(this, "Введите название фильма", Toast.LENGTH_SHORT).show()
            }
        }

        loadMovies("avengers")
    }

    private fun loadMovies(query: String) {

        val url = "https://www.omdbapi.com/?s=$query&type=movie&apikey=$apiKey"

        val request = JsonObjectRequest(
            url,
            null,
            { response ->

                movies.clear()

                if (response.getString("Response") == "True") {

                    val array = response.getJSONArray("Search")

                    for (i in 0 until array.length()) {
                        val item = array.getJSONObject(i)

                        val movie = Movie(
                            item.getString("Title"),
                            item.getString("Year"),
                            item.getString("imdbID"),
                            item.getString("Poster")
                        )

                        movies.add(movie)
                    }

                    adapter.notifyDataSetChanged()

                } else {
                    Toast.makeText(
                        this,
                        "Фильмы не найдены",
                        Toast.LENGTH_SHORT
                    ).show()

                    adapter.notifyDataSetChanged()
                }
            },
            {
                Toast.makeText(
                    this,
                    "Ошибка загрузки фильмов. Проверьте интернет и API-ключ",
                    Toast.LENGTH_LONG
                ).show()
            }
        )

        Volley.newRequestQueue(this).add(request)
    }
}