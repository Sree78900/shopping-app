package com.example.shopping

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class ProductDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_details)

        val imageView: ImageView = findViewById(R.id.detailImage)
        val titleView: TextView = findViewById(R.id.detailTitle)
        val priceView: TextView = findViewById(R.id.detailPrice)
        val ratingView: TextView = findViewById(R.id.detailRating)
        val descView: TextView = findViewById(R.id.detailDescription)

        val title = intent.getStringExtra("title")
        val price = intent.getDoubleExtra("price", 0.0)
        val image = intent.getStringExtra("image")
        val rate = intent.getDoubleExtra("rate", 0.0)
        val count = intent.getIntExtra("count", 0)
        val description = intent.getStringExtra("description")

        titleView.text = title
        priceView.text = "₹ $price"
        ratingView.text = "⭐ $rate ($count reviews)"
        descView.text = description

        Glide.with(this).load(image).into(imageView)
    }
}
