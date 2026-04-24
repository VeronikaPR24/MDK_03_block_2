package com.example.kalinovskaya

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.SeekBar
import android.widget.TextView

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val seekbar = findViewById<SeekBar>(R.id.seekBar)
        val monthPay = findViewById<TextView>(R.id.MonthPay)
        val pay = findViewById<EditText>(R.id.Pay)
        val seekbarrub = findViewById<TextView>(R.id.seekBarRub)

        seekbar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener{
                override fun onProgressChanged(p0: SeekBar?, p1: Int, p2: Boolean) {

                }

                override fun onStartTrackingTouch(p0: SeekBar?) {
                }

                override fun onStopTrackingTouch(p0: SeekBar?) {
                }
            })
    }

    fun Back() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}