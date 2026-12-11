package sg.edu.nus.iss.androidwalkthrough20261210

import android.content.ContentResolver
import android.graphics.Bitmap
import android.os.CancellationSignal
import android.util.Size
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class PhotoAdapter(
    private val contentResolver: ContentResolver,
    private val cellSize: Int) : RecyclerView.Adapter<PhotoAdapter.PhotoViewHolder>() {

    private  var photos: List<Photo> = emptyList()

    class PhotoViewHolder(val imageView: ImageView) : RecyclerView.ViewHolder(imageView){
        var photoId = -1L

        var signal : CancellationSignal? = null
    }


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): PhotoViewHolder {
        val imageView = LayoutInflater.from(parent.context).inflate(R.layout.photo_item, parent, false) as ImageView
        imageView.layoutParams.height = cellSize
        return PhotoViewHolder(imageView)
    }

    override fun onBindViewHolder(
        holder: PhotoViewHolder,
        position: Int
    ) {
        val photo = photos[position]
        holder.photoId = photo.id

        val signal = CancellationSignal()
        holder.signal = signal

        val bitmap = try {
            contentResolver.loadThumbnail(photo.uri, Size(cellSize, cellSize), signal)
        } catch(e: Exception) {

        }

        holder.imageView.setImageBitmap(bitmap as Bitmap?)
    }

    override fun getItemCount(): Int {
        return photos.size
    }

}