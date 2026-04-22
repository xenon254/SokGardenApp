package com.example.tembosokogarden

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signupbutton=findViewById<Button>(R.id.signup)
        val signinbutton=findViewById<Button>(R.id.signin)
        val about=findViewById<TextView>(R.id.about)
        about.setOnClickListener {
            val intent= Intent(this, About::class.java)
            startActivity(intent)
        }

        signinbutton.setOnClickListener {
            val intent= Intent(this, SignIn::class.java)
            startActivity(intent)
        }
        signupbutton.setOnClickListener {
            val intent= Intent(this, SignUp::class.java)
            startActivity(intent)
        }
        val recyclerView=findViewById<RecyclerView>(R.id.recyclerview)
        val progressbar=findViewById<ProgressBar>(R.id.progressbar)

        val api="https://sokogarden.alwaysdata.net/api/get_product"
        val helper= ApiHelper(this)
        helper.loadProducts(api,recyclerView,progressbar)
        val prefs=getSharedPreferences("user_session",MODE_PRIVATE)
        val isLoggedin=prefs.getBoolean("is_Logged_in",false)

        if(isLoggedin){
            signupbutton.visibility= View.GONE
            signinbutton.visibility= View.GONE
        }

    }
}