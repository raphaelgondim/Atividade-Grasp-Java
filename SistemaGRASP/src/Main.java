/*
 * Classe principal do sistema.
 *
 * Aqui utilizamos o Controller para executar
 * as ações da aplicação.
 */

public class Main {

    public static void main(String[] args) {

        ProdutoController controller = new ProdutoController();

        controller.cadastrarProduto("Notebook", 3500.00);
        controller.cadastrarProduto("Mouse Gamer", 120.00);
        controller.cadastrarProduto("Teclado Mecânico", 250.00);

        controller.listarProdutos();
    }
}