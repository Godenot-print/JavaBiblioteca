package model;

public class Livro {

    // 1. Atributos (Os 8 campos da foto)
    private int id;
    private String titulo;
    private String autor;
    private String genero;
    private String idioma;
    private int quantidade;
    private String preco;

    // 2. Construtor Vazio (Necessário para o DAO listar os dados)
    public Livro() {
    }

    // 3. Construtor Completo (Para facilitar a criação do objeto pelo Controller)
    public Livro(int id, String titulo, String autor, String genero, String idioma, int quantidade, String preco) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.idioma = idioma;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    // 4. Getters e Setters (As "portas" de entrada e saída de cada informação)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public String getPreco() { return preco; }
    public void setPreco(String preco) { this.preco = preco; }
   
};