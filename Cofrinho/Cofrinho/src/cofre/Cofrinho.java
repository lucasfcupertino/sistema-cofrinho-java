package cofre;

import java.util.ArrayList;

public class Cofrinho {
	
	ArrayList<Moeda> moedas = new ArrayList<>();
	
	// Percorre o array e mostra as informações de cada moeda
	private void listaMoedas() {
		for (int i = 0; i < moedas.size(); i++) {
	        System.out.print(i + " - ");
	        moedas.get(i).info();
		}
	}
	
	public void adicionar(Moeda m) {
		moedas.add(m);
		
	}
	
	// Remove uma moeda da lista pelo índice escolhido pelo usuário
	public void remover(int index) {
		if (index >= 0 && index < moedas.size())
			moedas.remove(index);
		
	}
	
	public void listagemMoedas(){
		listaMoedas();
		
	}
	
	// Soma o valor de todas as moedas convertidas para Real
	public double totalConvertido() {
		double total =  0;

		for (int i = 0; i < moedas.size(); i++) {
			total += moedas.get(i).converter();
		}
		return total;
		
	}
}
