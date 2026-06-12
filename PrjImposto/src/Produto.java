
public class Produto {

	 private String codigo;
	 private String descricao;
	 private double valor;

	 public Produto(String codigo, String descricao, double valor) {
	     this.codigo = codigo;
	     this.descricao = descricao;
	     this.valor = valor;
	 }

	 public double getValor() {
		 return valor;
     }

	 public String getDescricao() {
		 return descricao;
	 }
	
	
}
