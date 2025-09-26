package com.example.retrofit

import android.media.Image
import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

class MainActivity : AppCompatActivity() {
    //lateinit var image: ImageView

    lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        recyclerView = findViewById(R.id.food_recipe)
        recyclerView.layoutManager = LinearLayoutManager(this)
        /*image = findViewById(R.id.food_pic)
        val url = "https://cdn.dummyjson.com/recipe-images/2.webp"
        Glide.with(this)
            .load(url)
            .into(image)*/


//1. Create retrofit object
        val retrofit = Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()

//2. Let retrofit create an object from interface
        val service = retrofit.create(FoodService::class.java)

//3. Call method within the interface ya3ni haynadi 3ala el fun elli fih
        service.listAllRecipes().enqueue(object:Callback<FoodRecipes>{
            override fun onResponse(
                request: Call<FoodRecipes>,
                response: Response<FoodRecipes>) {

                val result = response.body()
                if(result != null){
                    val data: List<Recipe> = result.recipes // da list bagam3 fih el data 34an a3ml el recycler view
                    val MyAdapter = FoodAdapter(data) // habtdi adif el adapter
                    recyclerView.adapter = MyAdapter

                    Log.i("TAG", "onResponse: ${result.recipes}")

                }
            }

            override fun onFailure(
                request: Call<FoodRecipes>,
                error: Throwable) {

                Log.i("TAG", "onFailure: ${error.message}")

            }
        })

    }
}