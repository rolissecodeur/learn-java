package ej;

public class Main {
	
	public static void main(String[] args) {
		int somme = Main.addition(8, 7);
		System.out.println(somme);
		affichage("Marty");
	}

	public static void affiche() {
		System.out.println("Une fonction en java a été exécutée");
	}
	
	public static int addition(final int entier1, final int entier2) {
		return entier1 + entier2;
	}
	
	public static void affichage(String texte) {
		System.out.println("Bonjour "+ texte);
	}

}
