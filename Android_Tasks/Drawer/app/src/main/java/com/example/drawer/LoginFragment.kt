package com.example.drawer

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import androidx.fragment.app.Fragment
import androidx.navigation.Navigation


class LoginFragment : Fragment() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_login, container, false)
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val name: EditText = view.findViewById(R.id.editTextName)
        val logBtn: Button = view.findViewById(R.id.buttonLogin)
        logBtn.setOnClickListener {

            //SENDER FRAGMENT
            val username = name.text.toString() //34an a2ra el kima mn el user
            val action = LoginFragmentDirections.actionLoginFragmentToHomeFragment("Welcome $username !") //baktb esm el class elli ana fih + klmt Directions w hatro7 el saf7a el tania w m3aya el kima
            Navigation.findNavController(view).navigate(action) //controller hwa elli byt7akm fl fragments (elli hwa el main)
        }
    }
}

