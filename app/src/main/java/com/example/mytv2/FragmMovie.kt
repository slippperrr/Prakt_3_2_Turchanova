package com.example.mytv2

import android.graphics.Bitmap
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.android.volley.toolbox.ImageRequest

class FragmMovie : Fragment() {

    override fun onCreateView( inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle? ): View
    {
        return inflater.inflate(R.layout.activity_fragm_movie, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val poster = view.findViewById<ImageView>(R.id.detailPoster)
        val title = view.findViewById<TextView>(R.id.detailTitle)
        val info = view.findViewById<TextView>(R.id.detailInfo)

        val imdbID = arguments?.getString("imdbID") ?: return

        info.text = "Загрузка..."

        OmdbApi.getMovieDetails(imdbID) { movie ->

            if (!isAdded) return@getMovieDetails

            if (movie == null) {
                info.text = "Не удалось загрузить информацию"
                return@getMovieDetails
            }

            title.text = movie.title

            info.text = "Year: ${movie.year}\n" +
                    "Genre: ${movie.genre}\n" +
                    "Director: ${movie.director}\n" +
                    "Actors: ${movie.actors}\n" +
                    "IMDb rating: ${movie.rating}\n\n" +
                    "Plot: ${movie.plot}"

            if (movie.poster.isNotEmpty() && movie.poster != "N/A") {

                val request = ImageRequest(
                    movie.poster,
                    { bitmap: Bitmap ->
                        if (isAdded) {
                            poster.setImageBitmap(bitmap)
                        }
                    },
                    0, 0,
                    ImageView.ScaleType.CENTER_CROP,
                    Bitmap.Config.RGB_565,
                    { }
                )

                OmdbApi.addImageRequest(request)
            }
        }
    }
}
