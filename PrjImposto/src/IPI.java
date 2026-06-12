public class IPI implements CalculadorDeImposto{
	private final double aliquota = 0.10;

	@Override
	public double calcular(double valor) {
		double resultado = valor*aliquota;
		return resultado;
	}
	
	

}
