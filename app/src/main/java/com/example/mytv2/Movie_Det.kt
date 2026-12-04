package com.example.mytv2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.android.volley.toolbox.ImageRequest
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley

class Movie_Det : Fragment() {

    companion object {
        fun newInstance(id: String): Movie_Det {
            val fragment = Movie_Det()

            val bundle = Bundle()
            bundle.putString("id", id)

            fragment.arguments = bundle

            return fragment
        }
    }

    private val apiKey = "ТВОЙ_КЛЮЧ_OMDB"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.activity_movie_det, container, false)

        val poster = view.findViewById<ImageView>(R.id.detail_poster)
        val title = view.findViewById<TextView>(R.id.detail_title)
        val year = view.findViewById<TextView>(R.id.detail_year)
        val genre = view.findViewById<TextView>(R.id.detail_genre)
        val rating = view.findViewById<TextView>(R.id.detail_rating)
        val description = view.findViewById<TextView>(R.id.detail_description)

        val id = arguments?.getString("id")

        val url = "https://www.omdbapi.com/?i=$id&plot=full&apikey=$apiKey"

        val request = JsonObjectRequest(
            url,
            null,
            { response ->

                title.text = response.getString("Title")
                year.text = "Год: ${response.getString("Year")}"
                genre.text = "Жанр: ${response.getString("Genre")}"
                rating.text = "Рейтинг IMDb: ${response.getString("imdbRating")}"
                description.text = response.getString("Plot")

                val posterUrl = response.getString("Poster")

                if (posterUrl != "N/A") {
                    val imageRequest = ImageRequest(
                        posterUrl,
                        { bitmap -> poster.setImageBitmap(bitmap) },
                        0,
                        0,
                        ImageView.ScaleType.FIT_CENTER,
                        null,
                        { }
                    )

                    Volley.newRequestQueue(requireContext()).add(imageRequest)
                }
            },
            {
                title.text = "Не удалось загрузить информацию"
            }
        )

        Volley.newRequestQueue(requireContext()).add(request)

        return view
    }
}