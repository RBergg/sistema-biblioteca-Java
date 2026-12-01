import java.util.ArrayList;
import java.util.Scanner;

public class MenuTerminal {


    private Scanner entrada = new Scanner(System.in);

    private Biblioteca biblioteca;

    public void iniciar() {

        int opcao = 0;

        do {

            System.out.println(" --------MENU-------- ");
            System.out.println(" ---SEJA BEM VINDO--- ");
            System.out.println(" 1. Cadastrar livro ");
            System.out.println(" 2. Listar livros ");
            System.out.println(" 3. Cadastrar leitor ");
            System.out.println(" 4. Listar leitores ");
            System.out.println(" 5. realizar empréstimo ");
            System.out.println(" 6. Registrar devolução ");
            System.out.println(" 7. Sair ");
            System.out.println(" --------MENU-------- ");

            System.out.print("O que deseja?: ");
            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarLivro();
                    break;
                case 2:
                    listarLivros();
                    break;
                case 3:
                    cadastrarLeitor();
                    break;
                case 4:
                    listarLeitores();
                    break;
                case 5:
                    realizarEmprestimo();
                    break;
                case 6:
                    registrarDevolucao();
                    break;
                case 7:
                    System.out.println("Finalizando operação.");
                    break;
                default:
                    System.out.println("Por favor, selecione uma opção valida.");
                    break;
            }

        } while (opcao != 7);
    }

    public MenuTerminal(Biblioteca biblioteca) {

        this.biblioteca = biblioteca;

    }

    public void cadastrarLivro() {
        System.out.print("Informe o titulo do livro: ");
        String titulo = entrada.nextLine();

        System.out.print("Informe o nome do autor: ");
        String autor = entrada.nextLine();

        System.out.print("Informe o ISBN do livro: ");
        String isbn = entrada.nextLine();

        System.out.print("Informe o ano de publicação: ");
        int anoPublicacao = entrada.nextInt();

        System.out.print("Informe a quantidade: ");
        int quantidade = entrada.nextInt();
        entrada.nextLine();

        try {
            Livro livro = new Livro(titulo, autor, isbn, anoPublicacao, quantidade);
            biblioteca.cadastrarLivro(livro);

            System.out.println("Livro cadastrado com sucesso.");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar livro: " + e.getMessage());
        }

    }

    public void listarLivros() {

        ArrayList<Livro> buscaLivros = biblioteca.listarLivros();

        if (buscaLivros.isEmpty()) {
            System.out.println("Nenhum livro cadastrado.");
        } else {
            for (Livro livro : buscaLivros) {
                System.out.println(livro);
            }
        }
    }

    public void cadastrarLeitor() {
        System.out.print("Informe o nome do leitor: ");
        String nome = entrada.nextLine();

        System.out.print("Informe o CPF do leitor: ");
        String cpfLeitor = entrada.nextLine();

        System.out.print("Informe o telefone do leitor: ");
        String telefoneLeitor = entrada.nextLine();

        System.out.print("Informe o endereço do leitor: ");
        String enderecoLeitor = entrada.nextLine();

        try {
            Leitor leitor = new Leitor(nome, cpfLeitor, telefoneLeitor, enderecoLeitor);
            biblioteca.cadastrarLeitor(leitor);

            System.out.println("Leitor cadastrado com sucesso.");
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar leitor: " + e.getMessage());
        }
    }

    public void listarLeitores() {

        ArrayList<Leitor> buscaLeitores = biblioteca.listarLeitores();

        if (buscaLeitores.isEmpty()) {
            System.out.println("Nenhum leitor cadastrado.");
        } else {
            for (Leitor leitor : buscaLeitores) {
                System.out.println(leitor);
            }
        }

    }

    public void realizarEmprestimo() {
        System.out.println("Informe o CPF do leitor: ");
        String cpfLeitor = entrada.nextLine();

        System.out.println("informe o ISBN do livro a ser emprestado:");
        String isbn = entrada.nextLine();

        Leitor leitorEncontrado = biblioteca.buscarLeitor(cpfLeitor);
        Livro livroEncontrado = biblioteca.buscarLivroPorIsbn(isbn);

        try {
            if (leitorEncontrado == null) {
                System.out.println("Não foi possível realizar o empréstimo. CPF não encontrado.");
            } else if (livroEncontrado == null) {
                System.out.println("Não foi possível realizar o empréstimo. ISBN não encontrado.");

            } else {
                biblioteca.realizarEmprestimo(leitorEncontrado, livroEncontrado);
                System.out.println("Empréstimo realizado.");
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao realizar empréstimo: " + e.getMessage());
        }

    }

    public void registrarDevolucao() {
        System.out.println("Informe o CPF do leitor: ");
        String cpfLeitor = entrada.nextLine();

        System.out.println("Informe o ISBN do livro: ");
        String isbn = entrada.nextLine();

        try {
            biblioteca.registrarDevolucao(cpfLeitor, isbn);
            System.out.println("Devolução efetuada com sucesso.");
        } catch (IllegalArgumentException e) {
            System.out.println("Ocorreu um erro na devolução: " + e.getMessage());
        }
    }

}
