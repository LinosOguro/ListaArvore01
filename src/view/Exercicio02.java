package view;

import br.edu.fateczl.arvore.caractere.ArvoreChar.Arvore;

public class Exercicio02 {

	public static void main(String[] args) {
		char[] vetor = {'M', 'F', 'S', 'D', 'J', 'P', 'U', 'A', 'E', 'H', 'Q', 'T', 'W', 'K'};
		Arvore arvore = new Arvore();
		
		for (char i : vetor) {
			arvore.insert(i);
		}
		
		arvore.remove('F');
		arvore.remove('U');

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
