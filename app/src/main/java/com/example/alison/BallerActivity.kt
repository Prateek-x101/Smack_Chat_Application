package com.example.alison

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import android.widget.ToggleButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class BallerActivity : baseActivity() {



    val togButBeg = findViewById<ToggleButton>(R.id.togButBeg)
    val togButBal = findViewById<ToggleButton>(R.id.togButBal)
    var skill = ""
    var league: String? = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_baller)




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    fun onBegClicked() {
        togButBal.isChecked = false
        skill = "beginner"
    }
    fun onBalClicked() {
        togButBeg.isChecked = false
        skill = "baller"
    }


    fun onFinishedClicked(view: View) {


        if (skill != "") {
            val excersiceActivity = Intent(this, exerciseActivity::class.java)
            excersiceActivity.putExtra(EXTRA_SKILL, skill)
            startActivity(excersiceActivity)
        }else {
            Toast.makeText(this, "Please select a league", Toast.LENGTH_SHORT).show()
        }
    }



}