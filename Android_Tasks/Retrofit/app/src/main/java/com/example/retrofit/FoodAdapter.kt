package com.example.retrofit

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class FoodAdapter(val data: List<Recipe>): RecyclerView.Adapter<FoodAdapter.MyViewHolder>() {

    lateinit var context: Context

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {

        context = parent.context

        ///Create View
        val layout: LayoutInflater = LayoutInflater.from(parent.context) //parent hwa el recycler view ba2olo enaha mawgouda fl context elli hwa el main

        //ask for layout parse
        val layoutRow: View = layout.inflate(R.layout.food_item , parent , false)

        return MyViewHolder(layoutRow)
    }

    override fun onBindViewHolder(
        holder: MyViewHolder,
        position: Int
    ) {
        val current : Recipe = data.get(position)
        holder.textFood.text = current.name
        Glide.with(context).load(current.image).into(holder.imageFood)
    }

    override fun getItemCount(): Int {
       return data.size
    }

    class MyViewHolder(val row: View): RecyclerView.ViewHolder(row){
        var imageFood : ImageView = row.findViewById(R.id.image_food)
        var textFood : TextView = row.findViewById(R.id.food_name)
    }

}