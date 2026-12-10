package sg.edu.nus.iss.androidwalkthrough20261210

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FourButtonsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_four_buttons)

        var btnYellow = findViewById<Button>(R.id.btnYellow)
        var btnBlue = findViewById<Button>(R.id.btnBlue)
        var btnGreen = findViewById<Button>(R.id.btnGreen)
        var btnRed = findViewById<Button>(R.id.btnRed)
        btnYellow.text = getString(R.string.locateNUS)
        btnBlue.text = getString(R.string.visitNUS)
        btnGreen.text = getString(R.string.callNUS)
        btnRed.text = getString(R.string.emailNUS)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}