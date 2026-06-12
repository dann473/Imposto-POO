
public class ISS implements CalculadorDeImposto{
	private final double aliquota = 0.05;

	@Override
	public double calcular(double valor) {
		double resultado = valor*aliquota;
		return resultado;
	}
}
	