package sg.edu.nus.iss.androidwalkthrough20261210

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView


//data class ListItem ( val title: String = "" )

class CustomAdapter(context: Context, private val items : List<String>) : ArrayAdapter<String>(context, 0, items) {

    private class ViewHolder(view: View) {
        val title: TextView = view.findViewById<TextView>(R.id.labelTitle)
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view: View
        val viewHolder : ViewHolder

        if (convertView  == null) {
            view = LayoutInflater.from(context).inflate(R.layout.fragment_list_view_item, parent, false)
            viewHolder = ViewHolder(view)
            view.tag = viewHolder
        } else {
            view = convertView
            viewHolder = view.tag as ViewHolder
        }

        // row item to populate for each row
        val item = items[position]
        viewHolder.title.text = item

        return view
    }
}
