package BibliotecaRepository;

import BibliotecaController.LivroController;
import BibliotecaService.LivroService;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import BibliotecaEntity.Livro;
import java.util.*;

public class LivroRepositoryMemoria implements LivroRepository {
    private final Map<Integer, Livro> livros = new HashMap<>();

    @Override
    public Livro salvar(Livro livro) {
        if (livro == null) throw new IllegalArgumentException("Livro não pode ser nulo!");
        livros.put(livro.getId(), livro);
        return livro;
    }

    @Override
    public List<Livro> listarTodos() {
        return new ArrayList<>(livros.values());
    }

    @Override
    public Optional<Livro> buscarPorId(int id) {
        return Optional.ofNullable(livros.get(id));
    }

    @Override
    public Optional<Livro> buscarPorIsbn(String isbn) {
        return livros.values().stream()
                .filter(l -> l.getIsbn().equals(isbn))
                .findFirst();
    }

    @Override
    public boolean atualizar(Livro livro) {
        if (livro == null || !livros.containsKey(livro.getId()))
            return false;
        livros.put(livro.getId(), livro);
        return true;
    }

    @Override
    public boolean deletar(int id) {
        return livros.remove(id) != null;
    }

    @Override
    public int contar() { return livros.size(); }
}

