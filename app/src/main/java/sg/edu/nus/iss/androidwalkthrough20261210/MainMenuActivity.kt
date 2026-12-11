package sg.edu.nus.iss.androidwalkthrough20261210

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainMenuActivity : AppCompatActivity() {
    private lateinit var btnShowFourButtons : Button
    private lateinit var btnListViewDemo : Button
    private lateinit var btnZodiacDemo : Button
    private lateinit var btnMiniWorkshop1b : Button

    private lateinit var btnPhotoActivity: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_menu)

        initComponents()

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
    }

    fun initComponents() {
        btnShowFourButtons = findViewById<Button>(R.id.btnShowFourButtons)
        btnListViewDemo = findViewById<Button>(R.id.btnListViewDemo)
        btnZodiacDemo = findViewById<Button>(R.id.btnZodiacDemo)
        btnMiniWorkshop1b = findViewById<Button>(R.id.btnMiniWorkshop1b)
        btnPhotoActivity = findViewById<Button>(R.id.btnPhotoActivity)

        btnShowFourButtons.setOnClickListener { display(this@MainMenuActivity, FourButtonsActivity::class.java) }
        btnListViewDemo.setOnClickListener { display(this@MainMenuActivity, ListViewDemoActivity::class.java) }
        btnZodiacDemo.setOnClickListener { display(this@MainMenuActivity, ChineseZodiacActivity::class.java) }
        btnMiniWorkshop1b.setOnClickListener { display(this@MainMenuActivity,
            MiniWorkshop1bActivity::class.java) }
        btnPhotoActivity.setOnClickListener { display(this@MainMenuActivity,
            PhotoActivity::class.java) }
    }

    fun display(context: Context, cls: Class<*>) {
        val intent = Intent(context, cls)
        startActivity(intent)
    }

}