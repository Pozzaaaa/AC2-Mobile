package com.example.ac2;

public class Filme {
    private String id;
    private String titulo;
    private String diretor;
    private String genero;
    private int ano;
    private boolean viuNoCinema;

    // 🔹 Construtor vazio exigido pelo Firestore
    public Filme() {
    }

    public Filme(String id, String titulo, String diretor, String genero, int ano, boolean viuNoCinema) {
        this.id = id;
        this.titulo = titulo;
        this.diretor = diretor;
        this.genero = genero;
        this.ano = ano;
        this.viuNoCinema = viuNoCinema;
    }


    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDiretor() { return diretor; }
    public void setDiretor(String diretor) { this.diretor = diretor; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public boolean isViuNoCinema() { return viuNoCinema; }
    public void setViuNoCinema(boolean viuNoCinema) { this.viuNoCinema = viuNoCinema; }
}
