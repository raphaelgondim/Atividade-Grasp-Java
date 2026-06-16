/*
 * Classe Produto
 *
 * GRASP - Creator:
 * Esta classe é responsável por representar um produto.
 * Os objetos Produto serão criados pelo ProdutoController,
 * pois ele possui as informações necessárias para sua criação.
 */

public class Produto {

    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public void exibirInformacoes() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
    }
}