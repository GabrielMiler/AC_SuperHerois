package com.example.ac_superherois

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FinalActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_final)

        val nome = intent.getStringExtra("nome") ?: "Herói"
        val hero = intent.getStringExtra("hero") ?: "Herói Misterioso"
        val desc = intent.getStringExtra("desc") ?: ""

        val tvNome = findViewById<TextView>(R.id.tv_nome)
        val tvHero = findViewById<TextView>(R.id.tv_hero)
        val tvDesc = findViewById<TextView>(R.id.tv_desc)
        val img = findViewById<ImageView>(R.id.img_hero)
        val btShare = findViewById<Button>(R.id.bt_share)
        val btWeb = findViewById<Button>(R.id.bt_web)

        tvNome.text = "Olá, $nome!"
        tvHero.text = "Você é: $hero"
        tvDesc.text = desc

        // small image choice
        when(hero) {
            "Homem de Ferro" -> img.setImageResource(R.drawable.homem_de_ferro)
            "Hulk" -> img.setImageResource(R.drawable.hulk)
            "Thor" -> img.setImageResource(R.drawable.thor)
            else -> img.setImageResource(R.drawable.herois_marvel)
        }

        // implicit intent: share text
        btShare.setOnClickListener {
            val share = Intent(Intent.ACTION_SEND)
            share.type = "text/plain"
            val text = "$nome é $hero. $desc"
            share.putExtra(Intent.EXTRA_TEXT, text)
            startActivity(Intent.createChooser(share, "Compartilhar resultado"))
        }

        // implicit intent: open web search about hero
        btWeb.setOnClickListener {
            val url = when(hero) {
                "Homem de Ferro" -> "https://pt.wikipedia.org/wiki/Homem_de_Ferro"
                "Hulk" -> "https://pt.wikipedia.org/wiki/Hulk"
                "Thor" -> "https://pt.wikipedia.org/wiki/Thor"
                else -> "https://www.google.com/search?q=super+heroi"
            }
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }
    }
}
