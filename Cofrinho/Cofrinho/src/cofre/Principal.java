package cofre;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		
		Cofrinho c = new Cofrinho();
		Scanner sc = new Scanner(System.in);
		boolean f = true;
		
		// Loop principal do programa (gera o menu)
		while(f) {
			System.out.println("0 - Sair do programa");
			System.out.println("1 - Adicionar moeda");
			System.out.println("2 - Remover moeda");
			System.out.println("3 - Converter valor total");
			System.out.println("4 - Listar moedas");
			System.out.println("Digite um número: ");
			int escolha = sc.nextInt();
			
			// Switch principal para escolher a ação do usuário
			switch (escolha) {
				case 0: 
					f = false;
					break;
				case 1:
					System.out.println("0 - Cancelar");
					System.out.println("1 - Real");
					System.out.println("2 - Dólar");
					System.out.println("3 - Won");
					System.out.println("Digite o tipo de moeda: ");
					int escolha2 = sc.nextInt();
					
					if (escolha2 == 0) {
						break;
					}
					
					System.out.println("Digite o valor da moeda: ");
					double valor = sc.nextDouble();
					
					// Cria a moeda de acordo com o tipo escolhido
					switch (escolha2) {
						case 1:
							Real r = new Real();
							r.valor = valor;
							c.adicionar(r);
							break;
						case 2:
							Dolar d = new Dolar();
							d.valor = valor;
							c.adicionar(d);
							break;
						case 3: 							
							Won w = new Won();
							w.valor = valor;
							c.adicionar(w);
							break;
					}
				break;
				case 2:
					c.listagemMoedas();

					System.out.println("-1 - Cancelar");
					System.out.println("Digite o índice da moeda que deseja remover: ");
					int escolha3 = sc.nextInt();
					
					if (escolha3 == -1) {
						break;
					}
					
					c.remover(escolha3);
					System.out.println("----------");

					break;
				case 3:
					System.out.println("Total em reais no cofrinho: R$ " + c.totalConvertido());
					System.out.println("----------");

					break;
				case 4:
					c.listagemMoedas();
					System.out.println("----------");
					break;
						
			}
		}
	
	}

}
