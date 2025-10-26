package BibliotecaEntity;
import BibliotecaController.LivroController;
import BibliotecaService.LivroService;
import BibliotecaRepository.LivroRepository;
import BibliotecaRepository.LivroRepositoryMemoria;



import java.util.Objects;
import java.util.regex.Pattern;

public class Livro {
    private static int contadorId = 1;
    private int id;
    private String titulo;
    private String autor;
    private String isbn;
    private int anoPublicacao;
    private boolean disponivel;

    private static final Pattern ISBN_PATTERN = Pattern.compile("\\d{3}-\\d-\\d{4}-\\d{4}-\\d");

    public Livro(String titulo, String autor, String isbn, int anoPublicacao) {
        setTitulo(titulo);
        setAutor(autor);
        setIsbn(isbn);
        setAnoPublicacao(anoPublicacao);
        this.id = contadorId++;
        this.disponivel = true;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getIsbn() { return isbn; }
    public int getAnoPublicacao() { return anoPublicacao; }
    public boolean isDisponivel() { return disponivel; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().length() < 3)
            throw new IllegalArgumentException("Título inválido!");
        this.titulo = titulo.trim();
    }

    public void setAutor(String autor) {
        if (autor == null || autor.trim().length() < 3)
            throw new IllegalArgumentException("Autor inválido!");
        this.autor = autor.trim();
    }

    public void setIsbn(String isbn) {
        if (isbn == null || !ISBN_PATTERN.matcher(isbn).matches())
            throw new IllegalArgumentException("ISBN inválido (formato XXX-X-XXXX-XXXX-X)");
        this.isbn = isbn;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        if (anoPublicacao < 1500 || anoPublicacao > 2025)
            throw new IllegalArgumentException("Ano deve estar entre 1500 e 2025");
        this.anoPublicacao = anoPublicacao;
    }

    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    public String getIsbnFormatado() {
        return String.format("ISBN: %s", this.isbn);
    }

    @Override
    public String toString() {
        return String.format("%-5d %-30s %-20s %-20s %-5d %-10s",
                id, titulo, autor, isbn, anoPublicacao, (disponivel ? "Sim" : "Não"));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Livro)) return false;
        Livro livro = (Livro) o;
        return Objects.equals(isbn, livro.isbn);
    }

    @Override
    public int hashCode() { return Objects.hash(isbn); }
}