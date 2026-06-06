package view;

import br.edu.fateczl.arvore.inteiro.ArvoreInt.Arvore;

public class Exercicio03 {

	public static void main(String[] args) {
		int[] vetor = {7, 8, 3, 4, 2, 1, 6, 5};
		Arvore arvore = new Arvore();
		
		for (int i : vetor) {
			arvore.insert(i);
		}
		
		arvore.remove(7);
		arvore.remove(6);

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
