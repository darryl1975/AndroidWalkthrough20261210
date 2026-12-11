package sg.edu.nus.iss.androidwalkthrough20261210

import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.content.Context
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView

class ZodiacAdapter(context: Context, private val entries : List<ListEntry>) : ArrayAdapter<ListEntry>(context, 0, entries) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val row = convertView ?: LayoutInflater.from(context).inflate(R.layout.fragment_zodiac_row_item, parent, false)
        row.findViewById<ImageView>(R.id.imgZodiac).setImageResource(entries[position].iconRes)
        row.findViewById<TextView>(R.id.txtLabel).text = entries[position].label

        return row
    }
}