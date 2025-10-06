package com.example.blocodenotas

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditNotaActivity : AppCompatActivity() {
    private lateinit var etTitulo: EditText
    private lateinit var etConteudo: EditText
    private var notaId: Int = 0 // 0 para nova nota

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_nota)

        etTitulo = findViewById(R.id.etTitulo)
        etConteudo = findViewById(R.id.etConteudo)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        // Carrega dados se for edição
        notaId = intent.getIntExtra("nota_id", 0)
        if (notaId != 0) {
            etTitulo.setText(intent.getStringExtra("nota_titulo"))
            etConteudo.setText(intent.getStringExtra("nota_conteudo"))
        }

        btnSalvar.setOnClickListener {
            val titulo = etTitulo.text.toString().trim()
            val conteudo = etConteudo.text.toString().trim()

            if (titulo.isNotEmpty() || conteudo.isNotEmpty()) {
                val intent = Intent().apply {
                    putExtra("nota_id", notaId)
                    putExtra("nota_titulo", titulo)
                    putExtra("nota_conteudo", conteudo)
                }
                setResult(Activity.RESULT_OK, intent)
                finish()
            } else {
                Toast.makeText(this, "Preencha pelo menos um campo!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
