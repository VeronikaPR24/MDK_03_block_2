package com.example.kalinovskaya

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {
    private lateinit var sharedPreferences: SharedPreferences
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val login = findViewById<EditText>(R.id.etLogin)
        val pass = findViewById<EditText>(R.id.etPass)
        val btn = findViewById<EditText>(R.id.btn)

        sharedPreferences = getSharedPreferences("UserPref", Context.MODE_PRIVATE)
        val isFirst = sharedPreferences.getBoolean("isFirst", true)

        btn.setOnClickListener(){
            val loginPref = login.text.toString()
            val passPref = pass.text.toString()
            if(isFirst){
                if(loginPref.isEmpty() || passPref.isEmpty()){
                    DialogAlert("Ошибка", "Введите логин и пароль")
                }

                val editor = sharedPreferences.edit()
                editor.putString("login", loginPref)
                editor.putString("password", passPref)
                editor.putBoolean("isFirst", false)
                editor.apply()
                Registr()
            }else{
                val savedLogin = sharedPreferences.getString("login", "")
                val savedPass = sharedPreferences.getString("password", "")
                if(loginPref == savedLogin && passPref == savedPass){
                    Registr()
                }else{
                    DialogAlert("Ошибка", "Неправильно введеные данные")
                }
            }
        }
    }

    fun Registr() {
        val intent = Intent(this@MainActivity, SecondActivity::class.java)
        startActivity(intent)
        finish()
    }

    fun DialogAlert(title: String, message: String){
        AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("OK", null)
            .show()
    }
}