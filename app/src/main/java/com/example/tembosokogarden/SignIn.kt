package com.example.tembosokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams


class SignIn : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_sign_in)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val email=findViewById<EditText>(R.id.email)
        val password=findViewById<EditText>(R.id.password)
        val signin=findViewById<Button>(R.id.signin)
        val signuptext=findViewById<TextView>(R.id.signuptext)

        signuptext.setOnClickListener {
            val intent= Intent(this, SignUp::class.java)
            startActivity(intent)
        }

        signin.setOnClickListener {
//            initialize api helper
            val helper= ApiHelper(applicationContext)

            val api="https://sokogarden.alwaysdata.net/api/signin"


            val data= RequestParams()
            data.put("email",email.text.toString())
            data.put("password",password.text.toString())
         helper.post_login(api,data)
        }
    }
}