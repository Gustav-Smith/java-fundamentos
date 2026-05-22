
// ═══════════════════════════════════════
// CLASSE PAI — comportamento comum
// ═══════════════════════════════════════

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class ItemBiblioteca {

    protected String titulo;
    protected String autor;
    protected boolean disponivel;

    public ItemBiblioteca(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponivel = true;
    }

    public void exibirInfo() {
        String status = disponivel ? "Disponivel" : "Emprestado";
        System.out.println("[" + status + "] " + titulo + " — " + autor);
    }
}

// ═══════════════════════════════════════
// HERANÇA — Livro e Revista estendem Item
// ═══════════════════════════════════════
class livro extends ItemBiblioteca {

    private int numeroPaginas;

    public livro(String titulo, String autor, int numeroPaginas) {
        super(titulo, autor);
        this.numeroPaginas = numeroPaginas;
    }

    // POLIMORFISMO — sobrescreve o método do pai
    @Override
    public void exibirInfo() {
        super.exibirInfo(); // chama o método do pai
        System.out.println("Páginas: " + numeroPaginas);
    }
}

class Revista extends ItemBiblioteca {

    private int edicao;

    public Revista(String titulo, String autor, int edicao) {
        super(titulo, autor);
        this.edicao = edicao;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Edição: " + edicao);
    }
}

// ═══════════════════════════════════════
// ENCAPSULAMENTO — atributos privados
// ═══════════════════════════════════════
class Usuario {

    private String nome;
    private String email;
    private List<ItemBiblioteca> itensEmprestados;

    public Usuario(String nome, String email) {
        this.nome = nome;
        this.email = email;
        this.itensEmprestados = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public void pegarEmprestado(ItemBiblioteca item) {
        if (!item.disponivel) {
            System.out.println("'" + item.titulo + "' não está disponível!");
            return;
        }
        item.disponivel = false;
        itensEmprestados.add(item);
        System.out.println(nome + " pegou emprestado: " + item.titulo);
    }

    public void devolver(ItemBiblioteca item) {
        if (itensEmprestados.remove(item)) {
            item.disponivel = true;
            System.out.println(nome + " devolveu: " + item.titulo);
        } else {
            System.out.println(nome + " não tem esse item!");
        }
    }

    public void listarEmprestimos() {
        if (itensEmprestados.isEmpty()) {
            System.out.println(nome + " não tem itens emprestados.");
            return;
        }
        System.out.println("\nEmpréstimos de " + nome + ":");
        itensEmprestados.forEach(i -> System.out.println("  • " + i.titulo));
    }
}

// ═══════════════════════════════════════
// COLLECTIONS + STREAMS — coração da API
// ═══════════════════════════════════════
class Biblioteca {

    private String nome;
    private List<ItemBiblioteca> acervo;

    public Biblioteca(String nome) {
        this.nome = nome;
        this.acervo = new ArrayList<>();
    }

    public void adicionar(ItemBiblioteca item) {
        acervo.add(item);
        System.out.println("Adicionado ao acervo: " + item.titulo);
    }

    public void listarTodos() {
        System.out.println("\n=== Acervo da " + nome + " ===");
        acervo.forEach(ItemBiblioteca::exibirInfo);
    }

    public void listarDisponiveis() {
        System.out.println("\n=== Disponíveis ===");
        acervo.stream()
                .filter(i -> i.disponivel)
                .forEach(ItemBiblioteca::exibirInfo);
    }

    public void buscarPorAutor(String autor) {
        System.out.println("\n=== Buscar por autor: " + autor + "===");
        List<ItemBiblioteca> resultados = acervo.stream()
                .filter(i -> i.autor.equalsIgnoreCase(autor))
                .collect(Collectors.toList());

        if (resultados.isEmpty()) {
            System.out.println("Nenhum item encontrado.");
        } else {
            resultados.forEach(ItemBiblioteca::exibirInfo);
        }
    }

    public long totalDisponiveis() {
        return acervo.stream().filter(i -> i.disponivel).count();
    }
}

// ═══════════════════════════════════════
// MAIN — tudo junto funcionando
// ═══════════════════════════════════════
public class BibliotecaApp {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca("Biblioteca central");

        livro livro1 = new livro("1984", "George Orwell", 328);
        livro livro2 = new livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1178);
        Revista revista1 = new Revista("National Geographic", "Vários autores", 202);

        biblioteca.adicionar(livro1);
        biblioteca.adicionar(livro2);
        biblioteca.adicionar(revista1);

        Usuario gustavo = new Usuario("Gustavo", "gustavo@gmail.com");
        Usuario maria = new Usuario("Maria", "maria@gmail.com");

        System.out.println("\n--- Empréstimo ---");
        gustavo.pegarEmprestado(livro1);
        maria.pegarEmprestado(livro1); // já emprestado
        maria.pegarEmprestado(livro2);

        biblioteca.listarTodos();
        biblioteca.listarDisponiveis();
        biblioteca.buscarPorAutor("George Orwell");

        gustavo.listarEmprestimos();
        maria.listarEmprestimos();

        System.out.println("\n--- Devoluções ---");
        gustavo.devolver(livro1);
        biblioteca.listarDisponiveis();

        System.out.println("\nTotal disponíveis: " + biblioteca.totalDisponiveis());
    }
}