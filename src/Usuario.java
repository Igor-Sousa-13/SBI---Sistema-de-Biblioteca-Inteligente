public class Usuario {
    private static int contadorIds = 1;

    private int id;
    private String nome;
    private String identificacao;
    private String contato;

    public Usuario(String nome, String identificacao, String contato) {
        this.id = contadorIds++;
        this.nome = nome;
        this.identificacao = identificacao;
        this.contato = contato;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getIdentificacao() {
        return identificacao;
    }

    public String getContato() {
        return contato;
    }

    public String toString() {
        return "ID: " + id + "\nNome: " + nome + "\nIdentificação: " + identificacao + "\nContato: " + contato;
    }

    public void listarHistorico() {
        // Será implementado quando criarmos a lógica de empréstimos
    }
}
