package ro.cunbm.activityresult

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.BufferedReader
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URL

class ImageGridActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: ImageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_image_grid)

        recyclerView = findViewById(R.id.imageGridView)
        recyclerView.layoutManager = GridLayoutManager(this, 3)

        lifecycleScope.launch(Dispatchers.IO) {
            val imageUrls = fetchImageUrls()
            withContext(Dispatchers.Main) {
                adapter = ImageAdapter(imageUrls)
                recyclerView.adapter = adapter
            }
        }
    }

    private fun fetchImageUrls(): List<String> {
        val urls = mutableListOf<String>()
        val baseUrl = "http://cti.ubm.ro/cmo/digits/"
        for (i in 0..9) {
            urls.add(baseUrl + "img$i.jpg")
        }
        urls.add(baseUrl + "imgA.jpg")
        urls.add(baseUrl + "imgB.jpg")
        return urls
    }
}
