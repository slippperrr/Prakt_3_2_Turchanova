package com.example.mytv2

import android.content.Context
import com.android.volley.Request
import com.android.volley.RequestQueue
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.ImageRequest
import com.android.volley.toolbox.Volley
import java.net.URLEncoder

object OmdbApi {

    private const val API_KEY = "f94002b1"
    private lateinit var queue: RequestQueue

    // Создание очереди запросов
    fun initialize(context: Context) {
        queue = Volley.newRequestQueue(context.applicationContext)
    }

    // Загрузка изображений
    fun addImageRequest(request: ImageRequest) {
        queue.add(request)
    }

    // Поиск фильмов по названию
    fun searchByTitle(title: String, year: String, callback: (List<Movie>) -> Unit) {

        val encodedTitle = URLEncoder.encode(title, "UTF-8")

        val url = "https://www.omdbapi.com/?apikey=$API_KEY&s=$encodedTitle&y=$year&type=movie"

        val request = JsonObjectRequest(
            Request.Method.GET, url, null,

            { json ->

                val result = ArrayList<Movie>()
                val array = json.optJSONArray("Search")

                if (array != null) {
                    for (i in 0 until array.length()) {

                        val item = array.getJSONObject(i)

                        val movie = Movie(
                            title = item.optString("Title"),
                            year = item.optString("Year"),
                            imdbID = item.optString("imdbID"),
                            poster = item.optString("Poster")
                        )

                        result.add(movie)
                    }
                }

                callback(result)
            },

            {
                callback(emptyList())
            }
        )

        queue.add(request)
    }

    // Получение подробной информации о фильме
    fun getMovieDetails(imdbID: String, callback: (Movie?) -> Unit) {

        val url = "https://www.omdbapi.com/?apikey=$API_KEY&i=$imdbID&plot=full"

        val request = JsonObjectRequest(
            Request.Method.GET, url, null,

            { json ->

                if (json.optString("Response") == "True") {

                    val movie = Movie(
                        title = json.optString("Title"),
                        year = json.optString("Year"),
                        imdbID = json.optString("imdbID"),
                        poster = json.optString("Poster"),
                        plot = json.optString("Plot"),
                        genre = json.optString("Genre"),
                        director = json.optString("Director"),
                        actors = json.optString("Actors"),
                        rating = json.optString("imdbRating")
                    )

                    callback(movie)

                } else {

                    android.util.Log.e(
                        "OMDB",
                        "Ошибка API: ${json.optString("Error")}"
                    )

                    callback(null)
                }
            },

            { error ->

                android.util.Log.e("OMDB", "Ошибка запроса", error)

                callback(null)
            }
        )

        queue.add(request)
    }

    fun getMoviesByGenre(genre: String, callback: (List<Movie>) -> Unit) {
        searchByTitle(genre, "") { movies ->
            callback(movies)
        }
    }
}
