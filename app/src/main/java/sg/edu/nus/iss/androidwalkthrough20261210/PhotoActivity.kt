package sg.edu.nus.iss.androidwalkthrough20261210

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.PackageManagerCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView

class PhotoActivity : AppCompatActivity() {

    private lateinit var btnAccess: Button

    private lateinit var photoRecycleView: RecyclerView

    private lateinit var adapter: PhotoAdapter

    // Step 1 - check permission
    fun readPermission() : String {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            return Manifest.permission.READ_MEDIA_IMAGES
        }
        else {
            return Manifest.permission.READ_EXTERNAL_STORAGE
        }
    }

    // Step 2 - prepare to load permission
    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
            if (!hasAnyAccess(readPermission()) && !shouldShowRequestPermissionRationale(readPermission())) {
                btnAccess.setText("Open Settings")
                btnAccess.setOnClickListener {
                    startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", packageName, null)))
                }
            }
        }

    private fun isGranted(permission: String) : Int {
        if (ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED) {
            return PackageManager.PERMISSION_GRANTED
        }
        else {
            return PackageManager.PERMISSION_DENIED
        }
    }

    // check for full access or partial access using this function
    private fun hasAnyAccess(permission: String) : Boolean {
        // full or no access
        if (isGranted(permission) == 1 ) return true
        else return false

    }

    private fun requestAccess() {
        val permissions = mutableListOf(readPermission())

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            permissions.add(Manifest.permission.READ_MEDIA_VISUAL_USER_SELECTED)
        }
        permissionLauncher.launch(permissions.toTypedArray())
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_photo)

        initComponent()

        val metrics = resources.displayMetrics
        adapter = PhotoAdapter(contentResolver, metrics.widthPixels)

        photoRecycleView.adapter = adapter

        if (savedInstanceState == null && !hasAnyAccess(readPermission())) requestAccess()
    }

    fun initComponent() {
        btnAccess = findViewById<Button>(R.id.btnAccess)
        photoRecycleView = findViewById<RecyclerView>(R.id.photoRecycleView)

    }

}