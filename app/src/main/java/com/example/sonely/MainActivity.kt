package com.example.sonely
import android.os.Bundle
import com.example.sonely.adapter.TrackAdapter
import com.example.sonely.viewmodel.MusicViewModel
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        android.util.Log.d("SONELY", "MainActivity started")

        val recycler = findViewById<RecyclerView>(R.id.recyclerTracks)
        val adapter = TrackAdapter()
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = adapter

        val vm = ViewModelProvider(this)[MusicViewModel::class.java]

        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                vm.tracks.collect { tracks ->
                    adapter.setTracks(tracks)
                }
            }

        }
        vm.loadTracks(BuildConfig.CLIENT_ID.trim())
    }

}