package BibliotecaService;

import BibliotecaController.LivroController;
import BibliotecaRepository.LivroRepository;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import BibliotecaRepository.LivroRepositoryMemoria;
import BibliotecaEntity.Livro;
import java.util.*;

public class LivroService {
    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    public Livro cadastrarLivro(String titulo, String autor, String isbn, int ano) {
        if (repository.buscarPorIsbn(isbn).isPresent())
            throw new IllegalArgumentException("ISBN já cadastrado!");
        Livro livro = new Livro(titulo, autor, isbn, ano);
        return repository.salvar(livro);
    }

    public List<Livro> listarLivros() {
        return repository.listarTodos();
    }

    public Optional<Livro> buscarLivroPorId(int id) {
        return repository.buscarPorId(id);
    }

    public boolean atualizarLivro(int id, String novoTitulo, String novoAutor, int novoAno) {
        Optional<Livro> opt = repository.buscarPorId(id);
        if (opt.isEmpty()) return false;
        Livro livro = opt.get();
        livro.setTitulo(novoTitulo);
        livro.setAutor(novoAutor);
        livro.setAnoPublicacao(novoAno);
        return repository.atualizar(livro);
    }

    public boolean removerLivro(int id) {
        return repository.deletar(id);
    }

    public boolean marcarComoIndisponivel(int id) {
        return alterarDisponibilidade(id, false);
    }

    public boolean marcarComoDisponivel(int id) {
        return alterarDisponibilidade(id, true);
    }

    private boolean alterarDisponibilidade(int id, boolean status) {
        Optional<Livro> opt = repository.buscarPorId(id);
        if (opt.isEmpty()) return false;
        Livro livro = opt.get();
        livro.setDisponivel(status);
        return repository.atualizar(livro);
    }
}
