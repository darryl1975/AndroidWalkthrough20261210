package sg.edu.nus.iss.androidwalkthrough20261210

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ListViewDemoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_list_view_demo)

        // 1. define ListView in XML and instantiate or find the ListView component
        var listView : ListView = findViewById<ListView>(R.id.listView)

        // 2. Prepare the data
        val items = listOf("apple", "banana", "cherry", "date", "elderberry", "fries", "grape", "hamburger", "ice cream", "jackfruit", "kiwi")

        // 2. Prepare the ArrayAdapter
//        val adapter = ArrayAdapter(this@ListViewDemoActivity, android.R.layout.simple_list_item_1, items)
//        listView.adapter = adapter
//
//        // 3. handle the item click
//        listView.setOnItemClickListener { _, _, pos, _ ->
//            var selectedItem = items[pos]
//
//            Toast.makeText(this@ListViewDemoActivity, selectedItem, Toast.LENGTH_SHORT).show()
//        }

            val customAdapter = CustomAdapter(this@ListViewDemoActivity, items)
            listView.adapter = customAdapter


        // 3. handle the item click
        listView.setOnItemClickListener { _, _, pos, _ ->
            var selectedItem = items[pos]

            Toast.makeText(this@ListViewDemoActivity, selectedItem, Toast.LENGTH_SHORT).show()
        }



//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
    }
}