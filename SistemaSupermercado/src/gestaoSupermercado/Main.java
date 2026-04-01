package gestaoSupermercado;

public class Main {
    public static void main(String[] args) {

        Fornecedor alimentacao = new Fornecedor("Doces da Lu", "123", "Brasil");
        Fornecedor tecnologia = new Fornecedor("Stark Industries", "5678", "EUA");

        Produto food = new ProdutoAlimenticio("Bolo de Morango", 111, 10.0, alimentacao, 3);
        Produto tech = new ProdutoEletronico("Notebook", 222, 2000.0, tecnologia, 24);

        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();
        carrinho.adicionarItem(food);
        carrinho.adicionarItem(tech);

        carrinho.processarCompra();
    }
}