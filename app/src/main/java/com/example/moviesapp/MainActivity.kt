  package com.example.moviesapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.DividerItemDecoration
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

  class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private val moviesList: MutableList<Movie> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(this@MainActivity)

//        recyclerView.addItemDecoration(DividerItemDecoration(this@MainActivity, DividerItemDecoration.VERTICAL))

        moviesList.add(Movie("The Avengers", "8/10", R.drawable.the_avengers))
        moviesList.add(Movie("Captain America Civil War", "7.9/10", R.drawable.civil_war))
        moviesList.add(Movie("John Wick Chapter 4", "7.6/10", R.drawable.chapter_4))
        moviesList.add(Movie("Deadpool & Wolverine", "7.5/10", R.drawable.dead_wolverine))
        moviesList.add(Movie("Avengers Endgame", "8.4/10", R.drawable.endgame))
        moviesList.add(Movie("Avengers Infinity War", "8.4/10", R.drawable.infinity_war))
        moviesList.add(Movie("Escape Plan", "6.7/10", R.drawable.escape_plan))
        moviesList.add(Movie("Furious 9", "5.2/10", R.drawable.furious_9))
        moviesList.add(Movie("Justice League", "6/10", R.drawable.justice_league))
        moviesList.add(Movie("Non-Stop", "6.9/10", R.drawable.non_stop))
        moviesList.add(Movie("Predator", "7.8/10", R.drawable.predator))
        moviesList.add(Movie("Rambo Last Blood", "6.1/10", R.drawable.rambo_lastblood))
        moviesList.add(Movie("SAW X", "6.6/10", R.drawable.saw_x))
        moviesList.add(Movie("Terminator 2 Judgment Day", "8.6/10", R.drawable.terminator_2))
        moviesList.add(Movie("The Dark Knight Rises", "8.4/10", R.drawable.the_dark_knight))
        moviesList.add(Movie("The Avengers", "8/10", R.drawable.the_avengers))
        moviesList.add(Movie("Captain America Civil War", "7.9/10", R.drawable.civil_war))
        moviesList.add(Movie("John Wick Chapter 4", "7.6/10", R.drawable.chapter_4))
        moviesList.add(Movie("Deadpool & Wolverine", "7.5/10", R.drawable.dead_wolverine))
        moviesList.add(Movie("Avengers Endgame", "8.4/10", R.drawable.endgame))
        moviesList.add(Movie("Avengers Infinity War", "8.4/10", R.drawable.infinity_war))
        moviesList.add(Movie("Escape Plan", "6.7/10", R.drawable.escape_plan))
        moviesList.add(Movie("Furious 9", "5.2/10", R.drawable.furious_9))
        moviesList.add(Movie("Justice League", "6/10", R.drawable.justice_league))
        moviesList.add(Movie("Non-Stop", "6.9/10", R.drawable.non_stop))
        moviesList.add(Movie("Predator", "7.8/10", R.drawable.predator))
        moviesList.add(Movie("Rambo Last Blood", "6.1/10", R.drawable.rambo_lastblood))
        moviesList.add(Movie("SAW X", "6.6/10", R.drawable.saw_x))
        moviesList.add(Movie("Terminator 2 Judgment Day", "8.6/10", R.drawable.terminator_2))
        moviesList.add(Movie("The Dark Knight Rises", "8.4/10", R.drawable.the_dark_knight))

        val adapter: RecyclerViewAdapter = RecyclerViewAdapter(moviesList)
        recyclerView.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}