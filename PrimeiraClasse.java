package colecoes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class PrimeiraClasse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lista = new Scanner(System.in);
		
		System.out.print("Insira a lista de nomes (nome-genêro(F ou M)) aqui separado por espaços: ");
		String entrada = lista.nextLine();
		
		//trim serve para remover espaços no inicio e fim da string
		//split("\\s+) serve para regularizar o input
		//split(" ") cortaria elementos onde houvesse apenas espaço
		String[] nomes = entrada.trim().split("\\s+");
		
		ArrayList<String> f = new ArrayList<>();
		ArrayList<String> m = new ArrayList<>();
		
		// separa o item em uma aray e elementos nome +
		for (String elemento : nomes) {
			String[] parte = elemento.split("-");
			String nome = parte [0];
			String genero = parte [1];
		
			if (genero.equalsIgnoreCase("F")) {
				f.add(nome);
			}else if (genero.equalsIgnoreCase("M")) {
				m.add(nome);
			}
		}	
		
		Collections.sort(f);
		Collections.sort(m);
		
		System.out.println("Mulheres:\n" + f);
		System.out.println("Homens:\n" + m);
	}

}