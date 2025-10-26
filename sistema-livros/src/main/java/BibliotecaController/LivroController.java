package BibliotecaController;
import BibliotecaService.LivroService;
import BibliotecaRepository.LivroRepository;
import BibliotecaRepository.LivroRepositoryMemoria;
import BibliotecaEntity.Livro;

import java.util.*;

public class LivroController {
    private final LivroService service;
    private final Scanner scanner = new Scanner(System.in);

    public LivroController(LivroService service) {
        this.service = service;
    }

    public void executar() {
        int opcao;
        do {
            System.out.println("\n=== SISTEMA DE GESTÃO DE LIVROS ===");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Listar Todos os Livros");
            System.out.println("3. Buscar Livro por ID");
            System.out.println("4. Atualizar Livro");
            System.out.println("5. Marcar como Indisponível");
            System.out.println("6. Marcar como Disponível");
            System.out.println("7. Remover Livro");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (opcao) {
                    case 1 -> cadastrar();
                    case 2 -> listar();
                    case 3 -> buscar();
                    case 4 -> atualizar();
                    case 5 -> indisponivel();
                    case 6 -> disponivel();
                    case 7 -> remover();
                    case 0 -> System.out.println("Saindo...");
                    default -> System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        } while (opcao != 0);
    }

    private void cadastrar() {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        System.out.print("ISBN (XXX-X-XXXX-XXXX-X): ");
        String isbn = scanner.nextLine();
        System.out.print("Ano de publicação: ");
        int ano = scanner.nextInt();
        scanner.nextLine();

        service.cadastrarLivro(titulo, autor, isbn, ano);
        System.out.println("Livro cadastrado com sucesso!");
    }

    private void listar() {
        System.out.printf("%-5s %-30s %-20s %-20s %-5s %-10s%n", "ID", "Título", "Autor", "ISBN", "Ano", "Disp.");
        service.listarLivros().forEach(System.out::println);
    }

    private void buscar() {
        System.out.print("Informe o ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        service.buscarLivroPorId(id)
                .ifPresentOrElse(System.out::println, () -> System.out.println("Livro não encontrado."));
    }

    private void atualizar() {
        System.out.print("ID do livro: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Novo título: ");
        String titulo = scanner.nextLine();
        System.out.print("Novo autor: ");
        String autor = scanner.nextLine();
        System.out.print("Novo ano: ");
        int ano = scanner.nextInt();
        scanner.nextLine();

        if (service.atualizarLivro(id, titulo, autor, ano))
            System.out.println("Atualizado com sucesso!");
        else System.out.println("Livro não encontrado.");
    }

    private void indisponivel() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        if (service.marcarComoIndisponivel(id))
            System.out.println("Livro marcado como indisponível.");
        else System.out.println("Não encontrado.");
    }

    private void disponivel() {
        System.out.print("ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        if (service.marcarComoDisponivel(id))
            System.out.println("Livro disponível novamente.");
        else System.out.println("Não encontrado.");
    }

    private void remover() {
        System.out.print("ID para remover: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Confirmar (s/n): ");
        String conf = scanner.nextLine();
        if (conf.equalsIgnoreCase("s") && service.removerLivro(id))
            System.out.println("Livro removido.");
        else System.out.println("Operação cancelada.");
    }
}