package com.example.a32tvkivalkina


import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class MovieAdapter(//соединение между film и Movie
    private val movies: List<Movie>,
    private val onItemClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    class MovieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleTextView: TextView = itemView.findViewById(R.id.movieTitle)
        val descriptionTextView: TextView = itemView.findViewById(R.id.movieDescription)
        val imageView: ImageView = itemView.findViewById(R.id.movieImage)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {//создает
        val view = LayoutInflater.from(parent.context).inflate(R.layout.films, parent, false)//берем наш макет
        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {//задаем каждый
        val movie = movies[position]
        holder.titleTextView.text = movie.title
        holder.descriptionTextView.text = movie.description
        holder.imageView.setImageResource(movie.imageResId)
        holder.itemView.setOnClickListener {
            onItemClick(movie)
        }
    }
    override fun getItemCount(): Int = movies.size
}