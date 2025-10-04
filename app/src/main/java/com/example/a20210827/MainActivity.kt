package com.example.a20210827

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Switch
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    lateinit var textView1: TextView
    lateinit var switch1: Switch
    lateinit var textView2: TextView
    lateinit var rGroup1: RadioGroup
    lateinit var radioButton: RadioButton
    lateinit var radioButton2: RadioButton
    lateinit var radioButton3: RadioButton
    lateinit var imageView: ImageView
    lateinit var button3: Button
    lateinit var button4: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        title = "안드로이드  사진 보기"
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        textView1 = findViewById(R.id.textView1)
        switch1 = findViewById(R.id.switch1)
        textView2 = findViewById(R.id.textView2)
        rGroup1 = findViewById(R.id.rGroup1)
        radioButton = findViewById(R.id.radioButton)
        radioButton2 = findViewById(R.id.radioButton2)
        radioButton3 = findViewById(R.id.radioButton3)
        imageView = findViewById(R.id.imageView)
        button4 = findViewById(R.id.button4)
        button3 = findViewById(R.id.button3)

        // 스위치 켜짐/꺼짐 이벤트
        switch1.setOnCheckedChangeListener { _, isChecked ->
            if (isChecked) {
                textView2.visibility = android.view.View.VISIBLE
                rGroup1.visibility = android.view.View.VISIBLE
            } else {
                textView2.visibility = android.view.View.INVISIBLE
                rGroup1.visibility = android.view.View.INVISIBLE
            }
        }
        rGroup1.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.radioButton -> imageView.setImageResource(R.drawable.oreo)
                R.id.radioButton2 -> imageView.setImageResource(R.drawable.pie)
                R.id.radioButton3 -> imageView.setImageResource(R.drawable.q10)
        }

    }
        button4.setOnClickListener {
            textView2.visibility = android.view.View.INVISIBLE
            rGroup1.visibility = android.view.View.INVISIBLE
            switch1.isChecked = false
            imageView.setImageDrawable(null)
        }
        button3.setOnClickListener {
            finishAffinity()
        }

    }
}