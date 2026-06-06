package view;

import br.edu.fateczl.arvore.inteiro.ArvoreInt.Arvore;

public class Exercicio01 {

	public static void main(String[] args) {
		int[] vetor = {33, 15, 41, 38, 47, 34, 49, 43};
		Arvore arvore = new Arvore();
		
		for (int i : vetor) {
			arvore.insert(i);
		}

		try {
			System.out.print("Prefixo: ");
			arvore.prefixSearch();
			System.out.println("");
			System.out.print("Infixo: ");
			arvore.infixSearch();
			System.out.println("");
			System.out.print("Posfixo: ");
			arvore.postfixSearch();
			System.out.println("");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
