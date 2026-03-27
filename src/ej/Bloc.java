package ej;

public class Bloc {
	
	private String description;
	
	Bloc(final String description){
		this.description = "Ceci est un bloc du jeu Epicraft's Journey";
	}
	
	void afficherDescription() { 
		System.out.println(this.description);
	}
	
	public String getDescription() {
		return description;
	}
	
	public void setDescription(String description) {
		this.description = description;
	}

}
