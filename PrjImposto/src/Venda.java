import java.util.ArrayList;
import java.util.List;

public class Venda {
	
	 private List<Produto> produtos;
	 private List<CalculadorDeImposto> impostos;
	 
	 public Venda() {
		 produtos = new ArrayList<>();
	     impostos = new ArrayList<>();
	 }
	 
	 public void adicionarProduto(Produto produto) {
	       produtos.add(produto);
	 }

	 public void adicionarImposto(CalculadorDeImposto imposto) {
		 impostos.add(imposto);
	 }

	 public double calcularTotalProdutos() {
		 double total = 0;

	     for (Produto p : produtos) {
	    	 total += p.getValor();
	     }

	        return total;
	 }
	 public double calcularTotalImpostos() {
		 double valorProdutos = calcularTotalProdutos();
		 double totalImpostos = 0;

		 for (CalculadorDeImposto imposto : impostos) {
			 totalImpostos += imposto.calcular(valorProdutos);
	     }

		 return totalImpostos;
	 }

	 public double calcularTotalFinal() {
		 return calcularTotalProdutos() + calcularTotalImpostos();
	 }
}
