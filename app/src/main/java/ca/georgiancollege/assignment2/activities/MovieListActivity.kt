package ca.georgiancollege.assignment2.activities

import androidx.appcompat.app.AppCompatActivity
import ca.georgiancollege.assignment2.adapters.MovieAdapter
import ca.georgiancollege.assignment2.databinding.ActivityMovieListBinding
import ca.georgiancollege.assignment2.viewmodels.MovieViewModels

class MovieListActivity : AppCompatActivity() {
   private lateinit var binding: ActivityMovieListBinding
   private lateinit var movieViewModels: MovieViewModels
   private lateinit var movieAdapter: MovieAdapter

   override fun onCreate(savedInstance: Bundle?){
      super.onCreate(savedInstancestate)
      binding = ActivityMovieListBinding.inflate(layoutInflater)
      setContentView(binding.root)

      //viewModel
      movieViewModels = ViewModelsProvider(this)[MovieViewModels::class.java]

      //recyclerView setup
   }

}