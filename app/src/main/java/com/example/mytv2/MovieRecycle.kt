package com.example.mytv2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.toolbox.ImageRequest
import com.android.volley.toolbox.Volley

class MovieAdapter(
    private val movies: ArrayList<Movie>,
    private val onClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieHolder>() {

    class MovieHolder(view: View) : RecyclerView.ViewHolder(view) {
        val poster: ImageView = view.findViewById(R.id.poster)
        val title: TextView = view.findViewById(R.id.movie_title)
        val year: TextView = view.findViewById(R.id.movie_year)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.activity_movie_item, parent, false)

        return MovieHolder(view)
    }

    override fun onBindViewHolder(holder: MovieHolder, position: Int) {
        val movie = movies[position]

        holder.title.text = movie.title
        holder.year.text = movie.year
        holder.poster.setImageResource(android.R.drawable.ic_menu_gallery)

        if (movie.poster != "N/A") {
            val request = ImageRequest(
                movie.poster,
                { bitmap -> holder.poster.setImageBitmap(bitmap) },
                0,
                0,
                ImageView.ScaleType.CENTER_CROP,
                null,
                { }
            )

            Volley.newRequestQueue(holder.itemView.context).add(request)
        }

        holder.itemView.setOnClickListener {
            onClick(movie)
        }
    }

    override fun getItemCount(): Int {
        return movies.size
    }
}