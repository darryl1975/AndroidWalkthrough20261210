package sg.edu.nus.iss.androidwalkthrough20261210

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        var btnSubmit = findViewById<Button>(R.id.button)
        btnSubmit.text = getString(R.string.submit)
        btnSubmit.setOnClickListener { processSubmit() }

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
    }

    fun processSubmit() {
        var txtName = findViewById<EditText>(R.id.editTextText)
        var txtDate = findViewById<EditText>(R.id.editTextDate)

        var intent = Intent(this@MainActivity, DisplayMainActivity::class.java)
        intent.putExtra("name", txtName.text.toString())
        intent.putExtra("date", txtDate.text.toString())
        startActivity(intent)

//        Toast.makeText(this@MainActivity, "Submitted Successfully", Toast.LENGTH_SHORT).show()
    }
}