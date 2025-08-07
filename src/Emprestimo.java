import java.util.Date;

public class Emprestimo {
    private static int contadorIds = 1;

    private int id;
    private Livro livro;
    private Usuario usuario;
    private Date dataEmprestimo;
    private Date dataPrevistaDevolucao;
    private Date dataDevolucao;

    public Emprestimo(Livro livro, Usuario usuario, Date dataPrevistaDevolucao) {
        this.id = contadorIds++;
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = new Date(); // data atual
        this.dataPrevistaDevolucao = dataPrevistaDevolucao;
        this.dataDevolucao = null;
    }

    public void registrarDevolucao() {
        this.dataDevolucao = new Date(); // data atual
        livro.devolver();
    }

    public Date getDataDevolucao() {
        return dataDevolucao;
    }


    public boolean estaAtrasado() {
        if (dataDevolucao == null) return false;
        return dataDevolucao.after(dataPrevistaDevolucao);
    }

    public int getId() {
        return id;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public String toString() {
        return "Empréstimo ID: " + id +
                "\nLivro: " + livro.getTitulo() +
                "\nUsuário: " + usuario.getNome() +
                "\nData do Empréstimo: " + dataEmprestimo +
                "\nData Prevista de Devolução: " + dataPrevistaDevolucao +
                "\nData de Devolução: " + (dataDevolucao != null ? dataDevolucao : "Ainda não devolvido");
    }
}
