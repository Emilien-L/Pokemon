package model;

public enum TypePokemon {

	EAU("Eau"),
	FEU("Feu"),
	PLANTE("Plante");
	
	private String type;
	
	private TypePokemon(String type) {
		this.type = type;
	}
	
	public String toString() {
		return this.type;
	}
	
	
}
