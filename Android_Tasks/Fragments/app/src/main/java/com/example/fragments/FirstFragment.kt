package com.example.fragments

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView


//KDA 3AMALTLO SUBCLASS
private const val TAG = "FirstFragment"

class FirstFragment : Fragment() {
    lateinit var obj: String
    lateinit var sendBtn: Button
    lateinit var name: EditText
    lateinit var communicate: Communication

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.i(TAG, "onAttach: ")

    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.i(TAG, "onCreate: ")
        obj = "hello"
        //config  for non ui
        }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        Log.i(TAG, "onCreateView: ")
        // Inflate the layout for this fragment
        val view:View =  inflater.inflate(R.layout.fragment_first, container, false)
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) { //ha5ali hna el ui afdal
        super.onViewCreated(view, savedInstanceState)

        communicate = activity as Communication

        name = view.findViewById(R.id.name)
        sendBtn = view.findViewById(R.id.send)

        sendBtn.setOnClickListener {
            //send data
            val userInput = name.text.toString()
            communicate.respond(userInput)
         }
        Log.i(TAG, "onViewCreated: ") //el fun di 34an a3raf enaha 5alast el creation

    }

    override fun onStart() { //tbda2 bas hna m4 ba interact
        super.onStart()
        Log.i(TAG, "onStart: ")
    }

    override fun onResume() {// hna ba interact
        super.onResume()
        Log.i(TAG, "onResume: ")
    }

    override fun onPause() {// fakadt el focus bta3i m4 ba2dar a interact
        super.onPause()
        Log.i(TAG, "onPause: ")
    }

    override fun onStop() { //bt4ilo 5als
        super.onStop()
        Log.i(TAG, "onStop: ")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.i(TAG, "onDestroyView: ")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.i(TAG, "onDestroy: ")
    }

    override fun onDetach() { //btt4al mn el activity 5als
        super.onDetach()
        Log.i(TAG, "onDetach: ")
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.i(TAG, "onSaveInstanceState: ")
    }
}