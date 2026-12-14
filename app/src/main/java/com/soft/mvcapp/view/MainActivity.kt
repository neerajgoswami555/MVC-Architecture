package com.soft.mvcapp.view

import android.os.Bundle
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.enableEdgeToEdge
import com.soft.mvcapp.R

class MainActivity : ComponentActivity() {


    private val text by lazy { findViewById<TextView>(R.id.counter) }
    private val incrementBtn by lazy { findViewById<TextView>(R.id.incrementButton) }
    private val decrementBtn by lazy { findViewById<TextView>(R.id.decrementButton) }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

    }
}
