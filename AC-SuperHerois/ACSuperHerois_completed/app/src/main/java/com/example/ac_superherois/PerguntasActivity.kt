package com.example.ac_superherois

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PerguntasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_perguntas)

        val rg = findViewById<RadioGroup>(R.id.rg_tipo)
        val seek = findViewById<SeekBar>(R.id.seek_agressivo)
        val cb1 = findViewById<CheckBox>(R.id.cb_voar)
        val et = findViewById<EditText>(R.id.et_nome)
        val spinner = findViewById<Spinner>(R.id.spinner_cor)
        val btEnviar = findViewById<Button>(R.id.bt_enviar)

        // spinner setup
        val colors = arrayOf("Vermelho", "Azul", "Verde", "Preto")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, colors)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        btEnviar.setOnClickListener {
            var scoreIron = 0
            var scoreHulk = 0
            var scoreThor = 0
            // radio selection: tipo de heroi
            when (rg.checkedRadioButtonId) {
                R.id.rb1 -> { scoreIron += 2; scoreThor += 1 }
                R.id.rb2 -> { scoreHulk += 2 }
                R.id.rb3 -> { scoreThor += 2; scoreIron += 1 }
            }
            // seekbar: agressividade (0-100)
            val s = seek.progress
            if (s > 66) scoreHulk += 2 else if (s > 33) scoreIron += 1 else scoreThor += 1

            // checkbox: voar
            if (cb1.isChecked) {
                scoreThor += 2
                scoreIron += 1
            }

            // spinner color
            when (spinner.selectedItemPosition) {
                0 -> { scoreIron += 1 }
                1 -> { scoreThor += 1 }
                2 -> { scoreHulk += 1 }
                3 -> { scoreIron += 1; scoreHulk += 1 }
            }

            // name optional
            val nome = et.text.toString().ifBlank { "Herói Anônimo" }

            // determine winner
            val map = mapOf("Homem de Ferro" to scoreIron, "Hulk" to scoreHulk, "Thor" to scoreThor)
            val hero = map.maxByOrNull { it.value }?.key ?: "Herói Misterioso"
            val description = when(hero) {
                "Homem de Ferro" -> "Você é mais parecido com o Homem de Ferro: inteligente, tecnológico e estratégico."
                "Hulk" -> "Você é um herói de força bruta como o Hulk: poderoso e impulsivo."
                "Thor" -> "Você é como o Thor: nobre, ligado à coragem e, possivelmente, com poderes divinos."
                else -> "Você é único — um herói misterioso!"
            }

            val intent = Intent(this, FinalActivity::class.java)
            intent.putExtra("nome", nome)
            intent.putExtra("hero", hero)
            intent.putExtra("desc", description)
            startActivity(intent)
        }
    }
}
