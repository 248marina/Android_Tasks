package com.example.drawer

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView


class HomeFragment : Fragment() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false)
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val welcome: TextView = view.findViewById(R.id.textWelcome)

        // RECEIVER FRAGMENT
        val data = HomeFragmentArgs.fromBundle(arguments ?: Bundle()).username  //baktb esm el class elli ana fih + klmt Args w haysta2bl el kima

        if(data != null){
            welcome.text = data
        }
    }
}

