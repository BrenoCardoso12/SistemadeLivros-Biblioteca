package br.com.biblioteca.sistema_livros;

import BibliotecaController.LivroController;
import BibliotecaService.LivroService;
import BibliotecaRepository.LivroRepository;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import BibliotecaRepository.LivroRepositoryMemoria;
import BibliotecaEntity.Livro;

@SpringBootApplication
public class SistemaLivrosApplication {
    public static void main(String[] args) {
        LivroRepository repository = new LivroRepositoryMemoria();
        LivroService service = new LivroService(repository);
        LivroController controller = new LivroController(service);
        controller.executar();
    }
}