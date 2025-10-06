package com.example.blocodenotas

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

data class Nota(val id: Int, val titulo: String, val conteudo: String)

class MainActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: NotaAdapter
    private val notasList = mutableListOf<Nota>() // Lista em memória

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = NotaAdapter(notasList) { nota ->
            // Clique em nota: Editar (por enquanto, só Toast; expanda para EditActivity)
            val intent = Intent(this, EditNotaActivity::class.java).apply {
                putExtra("nota_id", nota.id)
                putExtra("nota_titulo", nota.titulo)
                putExtra("nota_conteudo", nota.conteudo)
            }
            startActivityForResult(intent, 1) // Para atualizar lista após edição
        }
        recyclerView.adapter = adapter

        // Adicionar notas de exemplo (para teste)
        if (notasList.isEmpty()) {
            notasList.add(Nota(1, "Nota 1", "Conteúdo da primeira nota."))
            notasList.add(Nota(2, "Nota 2", "Segunda nota de exemplo."))
            adapter.notifyDataSetChanged()
        }

        val fab: FloatingActionButton = findViewById(R.id.fabAddNota)
        fab.setOnClickListener {
            val intent = Intent(this, EditNotaActivity::class.java)
            startActivityForResult(intent, 1)
        }
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 1 && resultCode == RESULT_OK) {
            // Atualiza a lista após adicionar/editar
            adapter.notifyDataSetChanged()
        }
    }
}
