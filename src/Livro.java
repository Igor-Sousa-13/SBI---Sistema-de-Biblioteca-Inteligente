public class Livro {
    private static int contador = 1;
    private int id;
    private String titulo;
    private String autor;
    private int ano;
    private int quantidadeDisponivel;

    public Livro(String titulo, String autor, int ano, int quantidadeDisponivel) {
        this.id = contador++;
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public void emprestar() {
        if (quantidadeDisponivel > 0) {
            quantidadeDisponivel--;
        } else {
            throw new IllegalStateException("Não há exemplares disponíveis.");
        }
    }

    public void devolver() {
        quantidadeDisponivel++;
    }

    // Getters e toString()
    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAno() {
        return ano;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }



    @Override
    public String toString() {
        return "[" + id + "] " + titulo + " - " + autor + " (" + ano + ") - Disponível: " + quantidadeDisponivel;
    }
}
