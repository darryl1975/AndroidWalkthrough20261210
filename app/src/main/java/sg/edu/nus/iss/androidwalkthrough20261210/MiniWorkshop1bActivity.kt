package sg.edu.nus.iss.androidwalkthrough20261210

import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MiniWorkshop1bActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_mini_workshop1b)

        var imageView = findViewById<ImageView>(R.id.imageView)
        imageView?.setImageResource(R.drawable.android)

        var textView = findViewById<TextView>(R.id.textView2)
        textView.setText(getString(R.string.android))
        textView.textAlignment = View.TEXT_ALIGNMENT_CENTER
        textView.textSize = 30f
        textView.typeface = Typeface.create(Typeface.SERIF, Typeface.BOLD)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}