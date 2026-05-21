import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;

public class Estoque {

    // List --- lista ordenada, prmite duplicatas
    private List<String> produtos = new ArrayList<>();

    public void adicionar(String produto) {
        produtos.add(produto);
        System.out.println("Adicionado: " + produto);
    }

    public void remover(String produto) {
        produtos.remove(produto);
        System.out.println("Removido: " + produto);
    }

    public void listarTodos() {
        System.out.println("\n--- Estoque ---");
        produtos.forEach(p -> System.out.println(" • " + p));
    }

    public void buscarPorLetra(String letra) {
        // Stream - processa a lista como um pipeline
        List<String> resultado = produtos.stream()
                .filter(p -> p.startsWith(letra)) // filtra
                .sorted() // ordena
                .collect(Collectors.toList()); // coleta

        System.out.println("\nProdutos com '" + letra + "': " + resultado);
    }

    public long contarProdutos() {
        return produtos.stream().count();
    }

    public static void main(String[] args) {
        Estoque estoque = new Estoque();

        estoque.adicionar("Notebook");
        estoque.adicionar("Mouse");
        estoque.adicionar("Monitor");
        estoque.adicionar("Teclado");
        estoque.adicionar("Mousepad");

        estoque.listarTodos();
        estoque.buscarPorLetra("M");

        System.out.println("\nTotal: " + estoque.contarProdutos() + " produtos");

        estoque.remover("Mouse");
        estoque.listarTodos();
    }

}
