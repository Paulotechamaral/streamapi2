import java.util.*;
import java.util.stream.Collectors;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Notebook", 3450.99));
        produtos.add(new Produto("Teclado", 100.00));
        produtos.add(new Produto("Mouse", 98.00));
        produtos.add(new Produto("Monitor", 1049.98));
        produtos.add(new Produto("Desktop", 6099.99));
        produtos.add(new Produto("Headset", 99.99));
        produtos.add(new Produto("Mouse pad", 60.00));
        produtos.add(new Produto("Microfone", 650.99));
        produtos.add(new Produto("Caixa de Som", 320.99));

        //Filtrar produtos com valor > 100

        List<Produto> produtosCaros = produtos.stream()
                .filter(p -> p.getPreco() > 100)
                .collect(Collectors.toList());

        System.out.println("Produtos com preço > 100: ");
        produtosCaros.forEach(System.out::println);


        //Ordenar pelo nome

        List<Produto> produtosOrdenados = produtos.stream()
                .sorted(Comparator.comparing(Produto::getNome))
                .collect(Collectors.toList());

        System.out.println("Produtos Ordenados por nome: ");
        produtosOrdenados.forEach(System.out::println);

        //Buscar produto por nome
        System.out.println("Digite o nome do produto: ");
        String nomeBusca = scanner.nextLine();

        Optional<Produto> produtoEncontrado = produtos.stream().filter(p -> p.getNome().equalsIgnoreCase(nomeBusca)).findFirst();

        produtoEncontrado.ifPresentOrElse(
                p -> System.out.println("Produto Encontrado: " + p),() -> System.out.println("Produto nao encontrado.")
        );
    }
}
