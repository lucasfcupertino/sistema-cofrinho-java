package cofre;

public class Dolar extends Moeda{

	@Override
	public void info() {
		System.out.printf("Dólar: US$ %.2f%n", valor);
		
	}
	
	// Valor de conversão: 1 dólar = 5 reais
	@Override
	public double converter() {
		return valor * 5;
	}

}
