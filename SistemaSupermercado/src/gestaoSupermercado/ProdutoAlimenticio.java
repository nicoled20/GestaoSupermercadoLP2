package gestaoSupermercado;

public class ProdutoAlimenticio extends Produto {
	
    private int diasValidade;

    public ProdutoAlimenticio(String nome, int codigoBarras, double precoBase, Fornecedor fornecedor, int diasValidade) {
        super(nome, codigoBarras, precoBase, fornecedor);
        this.diasValidade = diasValidade;
    }

    @Override
    public double calcularPrecoFinal() {

        if (diasValidade <= 5) {
        	return precoBase + (precoBase * 0.3);
        } else {
        	return precoBase - (precoBase *0.2);
        }
    }
}
