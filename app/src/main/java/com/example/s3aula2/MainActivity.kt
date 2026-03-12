package com.example.s3aula2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- INÍCIO DA ATIVIDADE PRÁTICA ---

        // 1. Referencie os componentes do seu arquivo activity_main.xml
        // Substitua 'btnRecomendar' e 'editIdade' pelos IDs que você criou no layout
        val botao = findViewById<Button>(R.id.btnRecomendar)
        val campoIdade = findViewById<EditText>(R.id.editIdade)
        val textoResultado = findViewById<TextView>(R.id.txtResultado)

        // 2. Configure o que acontece ao clicar no botão
        botao.setOnClickListener {
            val idadeTexto = campoIdade.text.toString()

            if (idadeTexto.isNotEmpty()) {
                val idade = idadeTexto.toInt()
                // Chama a função de lógica e exibe o resultado [cite: 107]
                textoResultado.text = recomendarFilmes(idade)
            } else {
                textoResultado.text = "Por favor, digite uma idade."
            }
        }
    }

    // 3. Função de lógica (Estrutura de Controle) [cite: 105]
    fun recomendarFilmes(idade: Int): String {
        return when (idade) {
            in 0..12 -> "Recomendamos filmes infantis."
            in 13..18 -> "Recomendamos filmes adolescentes."
            else -> "Recomendamos filmes para adultos."
        }
    }

}
