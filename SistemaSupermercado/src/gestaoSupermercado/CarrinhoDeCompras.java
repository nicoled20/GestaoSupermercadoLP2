package gestaoSupermercado;

import java.util.ArrayList;

public class CarrinhoDeCompras {
	
    private ArrayList<Produto> itens = new ArrayList<>();

    public void adicionarItem(Produto produto) {
        itens.add(produto);
    }

    public void processarCompra() {
        double total = 0;

        for (Produto p : itens) {
            double precoFinal = p.calcularPrecoFinal(); 
            p.exibirResumo();
            
            System.out.println("Preço final: " + precoFinal);
            total += precoFinal;
        }

        System.out.println("TOTAL DA COMPRA: " + total);
    }
}
