import java.util.ArrayList;
import java.util.List;

/*
 * GRASP - Controller:
 * Esta classe recebe e coordena as operações do sistema.
 * Ela controla o cadastro e listagem dos produtos.
 *
 * GRASP - Creator:
 * Como esta classe possui os dados necessários para criar
 * um Produto, ela é responsável por instanciar objetos Produto.
 */

public class ProdutoController {

    private List<Produto> produtos;

    public ProdutoController() {
        produtos = new ArrayList<>();
    }

    public void cadastrarProduto(String nome, double preco) {

        // Aplicação do padrão Creator
        Produto produto = new Produto(nome, preco);

        produtos.add(produto);

        System.out.println("Produto cadastrado com sucesso!");
    }

    public void listarProdutos() {

        System.out.println("\n=== LISTA DE PRODUTOS ===");

        for (Produto produto : produtos) {
            produto.exibirInformacoes();
            System.out.println("--------------------");
        }
    }
}