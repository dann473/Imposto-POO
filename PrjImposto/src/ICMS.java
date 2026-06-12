
public class ICMS implements CalculadorDeImposto{
	private final double aliquota = 0.18;

	@Override
	public double calcular(double valor) {
		double resultado = valor*aliquota;
		return resultado;
	}
	
	

}
