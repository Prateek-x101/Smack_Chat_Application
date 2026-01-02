package com.example.alison

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import android.widget.ToggleButton
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



class LeagueActivity : baseActivity() {

    val togButMens = findViewById<ToggleButton>(R.id.togButMen)
    val togButWomens = findViewById<ToggleButton>(R.id.togButWomen)
    val togButCoed = findViewById<ToggleButton>(R.id.togButCoed)

    var selectedLeagues = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()



        setContentView(R.layout.activity_league)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }



    fun onCoedClicked(view: View) {
        togButMens.isChecked = false
        togButWomens.isChecked = false

        selectedLeagues = "co-ed"
    }

    fun onMensClicked(view: View) {
        togButCoed.isChecked = false
        togButWomens.isChecked = false
        selectedLeagues = "mens"
    }

    fun onWomensClicked(view: View) {
        togButCoed.isChecked = false
        togButMens.isChecked = false
        selectedLeagues = "womens"
    }


    fun leagueNextClicked(view: View) {

        if (selectedLeagues != "") {
            val skillActivity = Intent(this, BallerActivity::class.java)
            skillActivity.putExtra(EXTRA_LEAGUE,selectedLeagues)
            startActivity(skillActivity)
        } else {
            Toast.makeText(this, "Please select one of the leagues", Toast.LENGTH_SHORT).show()
        }
    }





}