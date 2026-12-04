package com.example.calculadoraimc

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etPeso = findViewById<EditText>(R.id.etPeso)
        val etAltura = findViewById<EditText>(R.id.etAltura)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            val pesoStr = etPeso.text.toString().trim().replace(',', '.')
            val alturaStr = etAltura.text.toString().trim().replace(',', '.')

            val peso = pesoStr.toDoubleOrNull()
            val alturaRaw = alturaStr.toDoubleOrNull()

            if (peso == null || peso <= 0.0) {
                etPeso.error = getString(R.string.erro_peso_invalido)
                tvResultado.text = getString(R.string.resultado_padrao)
                return@setOnClickListener
            }

            if (alturaRaw == null || alturaRaw <= 0.0) {
                etAltura.error = getString(R.string.erro_altura_invalida)
                tvResultado.text = getString(R.string.resultado_padrao)
                return@setOnClickListener
            }

            // Se o usuário digitar a altura em centímetros (ex.: 175), converte para metros (1.75)
            val alturaMetros = if (alturaRaw > 3.0) alturaRaw / 100.0 else alturaRaw

            val imc = peso / (alturaMetros * alturaMetros)
            val classificacao = classificarImc(imc)
            val imcFormatado = String.format(Locale.getDefault(), "%.2f", imc)

            tvResultado.text = getString(R.string.resultado_formato, imcFormatado, classificacao)
        }
    }

    private fun classificarImc(imc: Double): String {
        return when {
            imc < 18.5 -> getString(R.string.cat_abaixo_peso)
            imc < 25.0 -> getString(R.string.cat_peso_normal)
            imc < 30.0 -> getString(R.string.cat_sobrepeso)
            imc < 35.0 -> getString(R.string.cat_obesidade_1)
            imc < 40.0 -> getString(R.string.cat_obesidade_2)
            else -> getString(R.string.cat_obesidade_3)
        }
    }
}
