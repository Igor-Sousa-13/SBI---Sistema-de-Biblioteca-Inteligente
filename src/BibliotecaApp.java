import javax.swing.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class BibliotecaApp {

    private static List<Livro> livros = new ArrayList<>();
    private static List<Usuario> usuarios = new ArrayList<>();
    private static List<Emprestimo> emprestimos = new ArrayList<>();

    public static void main(String[] args) {
        String[] opcoes = {
                "1. Cadastrar Livro",
                "2. Cadastrar Usuário",
                "3. Realizar Empréstimo",
                "4. Devolver Livro",
                "5. Listar Empréstimos",
                "6. Sair"
        };

        while (true) {
            String opcao = (String) JOptionPane.showInputDialog(
                    null,
                    "Escolha uma opção:",
                    "Biblioteca Fácil",
                    JOptionPane.PLAIN_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );

            if (opcao == null || opcao.startsWith("6")) {
                JOptionPane.showMessageDialog(null, "Saindo do sistema.");
                break;
            }

            switch (opcao.charAt(0)) {
                case '1':
                    cadastrarLivro();
                    break;
                case '2':
                    cadastrarUsuario();
                    break;
                case '3':
                    realizarEmprestimo();
                    break;
                case '4':
                    devolverLivro();
                    break;


                // demais opções virão depois
                default:
                    JOptionPane.showMessageDialog(null, "Opção ainda não implementada.");
                    break;
            }
        }
    }

    private static void cadastrarLivro() {
        try {
            String titulo = JOptionPane.showInputDialog("Digite o título do livro:");
            String autor = JOptionPane.showInputDialog("Digite o autor do livro:");
            int ano = Integer.parseInt(JOptionPane.showInputDialog("Digite o ano de publicação:"));
            int quantidade = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade disponível:"));

            Livro livro = new Livro(titulo, autor, ano, quantidade);
            livros.add(livro);

            JOptionPane.showMessageDialog(null, "Livro cadastrado com sucesso:\n" + livro.toString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar livro. Verifique os dados.");
        }
    }

    private static void cadastrarUsuario() {
        try {
            String nome = JOptionPane.showInputDialog("Digite o nome do usuário:");
            String identificacao = JOptionPane.showInputDialog("Digite a identificação (CPF, matrícula, etc.):");
            String contato = JOptionPane.showInputDialog("Digite o contato:");

            Usuario usuario = new Usuario(nome, identificacao, contato);
            usuarios.add(usuario);

            JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso:\n" + usuario.toString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao cadastrar usuário. Verifique os dados.");
        }
    }

    private static void realizarEmprestimo() {
        try {
            if (livros.isEmpty() || usuarios.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Cadastre pelo menos um livro e um usuário primeiro.");
                return;
            }

            StringBuilder livrosDisponiveis = new StringBuilder("Livros disponíveis:\n");
            for (Livro l : livros) {
                livrosDisponiveis.append(l.getId()).append(" - ").append(l.getTitulo())
                        .append(" (Disponíveis: ").append(l.getQuantidadeDisponivel()).append(")\n");
            }
            int idLivro = Integer.parseInt(JOptionPane.showInputDialog(livrosDisponiveis + "\nDigite o ID do livro:"));

            Livro livroSelecionado = null;
            for (Livro l : livros) {
                if (l.getId() == idLivro) {
                    livroSelecionado = l;
                    break;
                }
            }

            if (livroSelecionado == null || livroSelecionado.getQuantidadeDisponivel() <= 0) {
                JOptionPane.showMessageDialog(null, "Livro não encontrado ou indisponível.");
                return;
            }

            StringBuilder usuariosDisponiveis = new StringBuilder("Usuários cadastrados:\n");
            for (Usuario u : usuarios) {
                usuariosDisponiveis.append(u.getId()).append(" - ").append(u.getNome()).append("\n");
            }
            int idUsuario = Integer.parseInt(JOptionPane.showInputDialog(usuariosDisponiveis + "\nDigite o ID do usuário:"));

            Usuario usuarioSelecionado = null;
            for (Usuario u : usuarios) {
                if (u.getId() == idUsuario) {
                    usuarioSelecionado = u;
                    break;
                }
            }

            if (usuarioSelecionado == null) {
                JOptionPane.showMessageDialog(null, "Usuário não encontrado.");
                return;
            }

            String diasTexto = JOptionPane.showInputDialog("Digite em quantos dias o livro deve ser devolvido:");
            int dias = Integer.parseInt(diasTexto);
            Date dataPrevista = new Date(System.currentTimeMillis() + (dias * 24L * 60 * 60 * 1000));

            livroSelecionado.emprestar();

            Emprestimo emprestimo = new Emprestimo(livroSelecionado, usuarioSelecionado, dataPrevista);
            emprestimos.add(emprestimo);

            JOptionPane.showMessageDialog(null, "Empréstimo realizado com sucesso!\n" + emprestimo.toString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao realizar empréstimo. Verifique os dados.");
        }
    }

    private static void devolverLivro() {
        try {
            // Filtrar apenas os empréstimos ainda não devolvidos
            List<Emprestimo> emprestimosAtivos = new ArrayList<>();
            for (Emprestimo e : emprestimos) {
                if (e.getDataDevolucao() == null) {
                    emprestimosAtivos.add(e);
                }
            }

            if (emprestimosAtivos.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Não há empréstimos pendentes para devolução.");
                return;
            }

            // Montar lista para escolha
            StringBuilder lista = new StringBuilder("Empréstimos pendentes:\n");
            for (Emprestimo e : emprestimosAtivos) {
                lista.append(e.getId()).append(" - Livro: ").append(e.getLivro().getTitulo())
                        .append(" | Usuário: ").append(e.getUsuario().getNome()).append("\n");
            }

            String input = JOptionPane.showInputDialog(lista + "\nDigite o ID do empréstimo a ser devolvido:");
            int id = Integer.parseInt(input);

            Emprestimo emprestimoSelecionado = null;
            for (Emprestimo e : emprestimosAtivos) {
                if (e.getId() == id) {
                    emprestimoSelecionado = e;
                    break;
                }
            }

            if (emprestimoSelecionado == null) {
                JOptionPane.showMessageDialog(null, "Empréstimo não encontrado.");
                return;
            }

            emprestimoSelecionado.registrarDevolucao();

            String mensagem = "Livro devolvido com sucesso!";
            if (emprestimoSelecionado.estaAtrasado()) {
                mensagem += "\nAtenção: devolução em atraso.";
            }

            JOptionPane.showMessageDialog(null, mensagem);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao devolver livro.");
        }
    }



}
