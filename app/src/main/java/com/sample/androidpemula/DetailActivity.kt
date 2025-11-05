package com.sample.androidpemula

import android.os.Build
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_PHILOSOPHER = "extra_philosopher"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.detail)

        val philosopher = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra(EXTRA_PHILOSOPHER, Philosopher::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra(EXTRA_PHILOSOPHER)
        }

        philosopher?.let { displayPhilosopher(it) }
        window.statusBarColor = ContextCompat.getColor(this, R.color.black)
    }

    private fun displayPhilosopher(philosopher: Philosopher) {
        val imgPhoto = findViewById<ImageView>(R.id.img_detail_philosopher)
        val tvName = findViewById<TextView>(R.id.tv_detail_name)
        val tvEra = findViewById<TextView>(R.id.tv_detail_era)
        val tvBirth = findViewById<TextView>(R.id.tv_detail_birth)
        val tvNationality = findViewById<TextView>(R.id.tv_detail_nationality)
        val tvKnownFor = findViewById<TextView>(R.id.tv_detail_known_for)
        val tvDescription = findViewById<TextView>(R.id.tv_detail_description)

        Glide.with(this)
            .load(philosopher.photoUrl)
            .placeholder(android.R.color.darker_gray)
            .error(android.R.color.darker_gray)
            .into(imgPhoto)

        tvName.text = philosopher.name
        tvEra.text = philosopher.era
        tvBirth.text = philosopher.birthYear
        tvNationality.text = philosopher.nationality
        tvKnownFor.text = philosopher.knownFor
        tvDescription.text = philosopher.description
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
