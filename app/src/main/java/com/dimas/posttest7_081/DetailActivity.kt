package com.dimas.posttest7_081

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.dimas.posttest7_081.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbarDetail)
        supportActionBar?.setDisplayShowTitleEnabled(true)

        val title = intent.getStringExtra("title")
        val description = intent.getStringExtra("description")
        val pages = intent.getStringExtra("pages")
        val coverUrl = intent.getStringExtra("coverUrl")
        val releaseDate = intent.getStringExtra("releaseDate")

        binding.tvDetailTitle.text = title
        binding.tvDetailDesc.text = description
        binding.tvDetailReleaseDate.text = releaseDate
        binding.tvDetailPages.text = "Pages: $pages"
        binding.ivDetailCover.load(coverUrl) {
            crossfade(true)
        }
    }
}