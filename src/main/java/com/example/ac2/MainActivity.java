package com.example.ac2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private FirebaseFirestore db;

    private EditText edtTitulo, edtDiretor, edtGenero, edtAno;
    private CheckBox checkCinema;
    private Button btnSalvar;
    private RecyclerView recyclerFilmes;

    private List<Filme> listaFilmes = new ArrayList<>();
    private FilmeAdpter adapter;

    private String editandoId = null; // se for diferente de null ele fica em modo edição

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //  aqui e pra inicializar o firebase e firestore
        db = FirebaseFirestore.getInstance();

        // conecta os componnts do layout
        edtTitulo = findViewById(R.id.edtTitulo);
        edtDiretor = findViewById(R.id.edtDiretor);
        edtGenero = findViewById(R.id.edtGenero);
        edtAno = findViewById(R.id.edtAno);
        checkCinema = findViewById(R.id.checkBox);
        btnSalvar = findViewById(R.id.btnSalvar);
        recyclerFilmes = findViewById(R.id.recyclerFilmes);

        // configura o RecyclerView ??
        recyclerFilmes.setLayoutManager(new LinearLayoutManager(this));
        adapter = new FilmeAdpter(listaFilmes, new FilmeAdpter.OnFilmeClickListener() {
            @Override
            public void onClick(Filme f) {
                //carregarParaEdicao(f);
            }

            @Override
            public void onLongClick(Filme f) {
               // confirmarExclusao(f);
            }
        });
        recyclerFilmes.setAdapter(adapter);

        // atualiza a lista em tempo real
       carregarFilmes();

        // botão salvar
        btnSalvar.setOnClickListener(v -> salvarOuAtualizarFilme());
    }


    private void salvarOuAtualizarFilme() {
        String titulo = edtTitulo.getText().toString().trim();
        String diretor = edtDiretor.getText().toString().trim();
        String genero = edtGenero.getText().toString().trim();
        String anoStr = edtAno.getText().toString().trim();
        boolean viuNoCinema = checkCinema.isChecked();

        if (titulo.isEmpty() || diretor.isEmpty() || genero.isEmpty() || anoStr.isEmpty()) {
            Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
            return;
        }

        int ano = Integer.parseInt(anoStr);

        if (editandoId == null) {
            // aqui e pra adicionar um novo filme
            DocumentReference ref = db.collection("filmes").document();
            Filme f = new Filme(ref.getId(), titulo, diretor, genero, ano, viuNoCinema);
            ref.set(f)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Filme adicionado!", Toast.LENGTH_SHORT).show();
                        limparCampos();
                    })
                    .addOnFailureListener(e -> Toast.makeText(this, "Erro: " + e.getMessage(), Toast.LENGTH_SHORT).show());
        } else {

            db.collection("filmes").document(editandoId)
                    .update("titulo", titulo,
                            "diretor", diretor,
                            "genero", genero,
                            "ano", ano,
                            "viuNoCinema", viuNoCinema)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Filme atualizado!", Toast.LENGTH_SHORT).show();
                        limparCampos();
                        btnSalvar.setText("Salvar");
                        editandoId = null;
                    });
        }
    }

    private void carregarFilmes() {
        db.collection("filmes")
                .addSnapshotListener((snapshots, e) -> {
                    if (e != null) {
                        Toast.makeText(this, "Erro ao carregar filmes!", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    listaFilmes.clear();
                    for (QueryDocumentSnapshot doc : snapshots) {
                        Filme f = doc.toObject(Filme.class);
                        listaFilmes.add(f);
                    }
                    adapter.atualizar(listaFilmes);
                });
    }

    /*private void confirmarExclusao(Filme f) {
        new AlertDialog.Builder(this)
                .setTitle("Excluir Filme")
                .setMessage("Deseja excluir \"" + f.getTitulo() + "\"?")
                .setPositiveButton("Sim", (dialog, which) -> {
                    db.collection("filmes").document(f.getId()).delete()
                            .addOnSuccessListener(unused -> Toast.makeText(this, "Filme excluído!", Toast.LENGTH_SHORT).show())
                            .addOnFailureListener(err -> Toast.makeText(this, "Erro: " + err.getMessage(), Toast.LENGTH_SHORT).show());
                })
                .setNegativeButton("Não", null)
                .show();
    }*/

    private void limparCampos() {
        edtTitulo.setText("");
        edtDiretor.setText("");
        edtGenero.setText("");
        edtAno.setText("");
        checkCinema.setChecked(false);


    }

    /*private void carregarParaEdicao(Filme f) {
        edtTitulo.setText(f.getTitulo());
        edtDiretor.setText(f.getDiretor());
        edtGenero.setText(f.getGenero());
        edtAno.setText(String.valueOf(f.getAno()));
        checkCinema.setChecked(f.isViuNoCinema());
        editandoId = f.getId();
        btnSalvar.setText("Atualizar");}*/
}
