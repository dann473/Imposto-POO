
public class Main {

	public static void main(String[] args) {
		Produto p1 = new Produto("001", "Notebook", 3000);
        Produto p2 = new Produto("002", "Mouse", 100);

        Venda venda = new Venda();

        venda.adicionarProduto(p1);
        venda.adicionarProduto(p2);

        venda.adicionarImposto(new ICMS());
        venda.adicionarImposto(new ISS());
        venda.adicionarImposto(new IPI());

        System.out.println("Valor Produtos: R$ " +
                venda.calcularTotalProdutos());

        System.out.println("Impostos: R$ " +
                venda.calcularTotalImpostos());

        System.out.println("Total Final: R$ " +
                venda.calcularTotalFinal());
    }
}
