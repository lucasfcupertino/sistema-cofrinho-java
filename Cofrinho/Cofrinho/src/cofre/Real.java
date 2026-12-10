package cofre;

public class Real extends Moeda{

	@Override
	public void info() {
		System.out.printf("Real: R$ %.2f%n", valor);
		
	}

	@Override
	public double converter() {
		return valor;
	}

}
