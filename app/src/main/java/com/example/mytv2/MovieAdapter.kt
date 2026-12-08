package com.example.mytv2

import android.content.Context
import android.graphics.Bitmap
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.toolbox.ImageRequest

class MovieAdapter( val context: Context, val list: ArrayList<Movie>, val onItemClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MyVH>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyVH {
        val root = LayoutInflater.from(context)
            .inflate(R.layout.activity_item_movie, parent, false)

        return MyVH(root)
    }

    class MyVH(itemView: View) : RecyclerView.ViewHolder(itemView) {

        val imageView: ImageView = itemView.findViewById(R.id.poster)
        val title: TextView = itemView.findViewById(R.id.movieTitle)
        val year: TextView = itemView.findViewById(R.id.movieYear)
        val desc: TextView = itemView.findViewById(R.id.movieDescription)
    }

    override fun onBindViewHolder(holder: MyVH, position: Int) {

        val movie = list[position]

        holder.title.text = movie.title
        holder.year.text = movie.year
        holder.desc.text = movie.plot

        // Нажатие на карточку фильма
        holder.itemView.setOnClickListener {
            onItemClick(movie)
        }

        holder.imageView.setImageResource(R.drawable.img)

        if (movie.poster.isNotEmpty() && movie.poster != "N/A") {

            val request = ImageRequest(
                movie.poster,
                { bitmap: Bitmap ->
                    holder.imageView.setImageBitmap(bitmap)
                },
                0, 0,
                ImageView.ScaleType.CENTER_CROP,
                Bitmap.Config.RGB_565,
                { }
            )

            OmdbApi.addImageRequest(request)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    fun update(newList: List<Movie>) {
        list.clear()
        list.addAll(newList)
        notifyDataSetChanged()
    }
}
