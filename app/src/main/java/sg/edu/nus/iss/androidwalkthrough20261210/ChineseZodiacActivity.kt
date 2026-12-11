package sg.edu.nus.iss.androidwalkthrough20261210

import android.os.Bundle
import android.widget.ListView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ChineseZodiacActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_chinese_zodiac)

        // 2. Prepare Data
        val zodiacData = listOf(
            ListEntry(R.drawable.rat, "Quick-witted, resourceful, adaptable"),
            ListEntry(R.drawable.ox, "Diligent, dependable, strong"),
            ListEntry(R.drawable.tiger, "Brave, confident, ambitioous"),
            ListEntry(R.drawable.rabbit, "Gentle, kind, diplomatic"),
            ListEntry(R.drawable.dragon, "Charismatic, energetic, lucky"),
            ListEntry(R.drawable.snake, "Wise, intuitive, composed"),
            ListEntry(R.drawable.horse, "Active, independent, Adventurous"),
            ListEntry(R.drawable.goat, "Calm, sympathetic, creative"),
            ListEntry(R.drawable.monkey, "Sharp, curious, playful"),
            ListEntry(R.drawable.rooster, "Observant, hardworking, direct"),
            ListEntry(R.drawable.dog, "Loyal, honest, protective"),
            ListEntry(R.drawable.pig, "Generous, sincere, easygoing"),
            )

        // 3. Prepare adapter and populate listview with adapter
        val listView = findViewById<ListView>(R.id.listView)
        listView.adapter = ZodiacAdapter(this@ChineseZodiacActivity, zodiacData)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}