package com.example.moviesapp

import android.media.Image
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class RecyclerViewAdapter(val moviesList: MutableList<Movie>): RecyclerView.Adapter<RecyclerViewAdapter.ViewHolder>() {

    class ViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

        var movieName: TextView = itemView.findViewById(R.id.movieName)
        var movieRating: TextView = itemView.findViewById(R.id.movieRatingText)
        var moviePoster: ImageView = itemView.findViewById(R.id.movieImageHolder)

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.movie_item, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
       return moviesList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentMovie = moviesList[position]

        holder.movieName.text = currentMovie.movieName
        holder.movieRating.text = currentMovie.movieRating
        holder.moviePoster.setImageResource(currentMovie.moviePoster)

        holder.itemView.setOnClickListener {

            Toast.makeText(holder.itemView.context, "You clicked on: " + currentMovie.movieName, Toast.LENGTH_SHORT).show()

        }
    }
}