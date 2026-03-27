package ej;

public class Main {
	
	public static void main(String[] args) {
		Main.commenteLaMeteo("");
		System.out.println(categorieDeFilm("Indiana Jones"));
	}
	
	public static String categorieDeFilm(final String film) {
		var resultat = switch(film) {
			case "Star Wars" -> "Science fiction";
			case "Blanche neige", "La coupe" -> "Disney";
			case "Indiana Jones" -> {
				String categorie = "Aventure";
				yield categorie;
			}
			default -> "Inconu";
 		};
 		return resultat;
	}

	public static void commenteLaMeteo(final String meteo) {
		switch(meteo) {
		
			case "soleil" -> System.out.println("Beau temps");
			
			case "nuage" -> System.out.println("Couvert");
			
			case "pluie" -> System.out.println("Mauvais temps");
			
			default -> System.out.println("I don't no");
		}
	}

}
