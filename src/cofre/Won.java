package cofre;

public class Won extends Moeda {

	@Override
	public void info() {
		System.out.printf("Won: ₩ %.2f%n", valor);
		
	}
	
	// Valor de conversão: 1 won = 0,003 reais
	@Override
	public double converter() {
		return valor * 0.003;
	}

}
