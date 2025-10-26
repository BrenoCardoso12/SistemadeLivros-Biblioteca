package BibliotecaRepository;
import BibliotecaController.LivroController;
import BibliotecaService.LivroService;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import BibliotecaEntity.Livro;


import java.util.*;

public interface LivroRepository {
    Livro salvar(Livro livro);
    List<Livro> listarTodos();
    Optional<Livro> buscarPorId(int id);
    Optional<Livro> buscarPorIsbn(String isbn);
    boolean atualizar(Livro livro);
    boolean deletar(int id);
    int contar();
}