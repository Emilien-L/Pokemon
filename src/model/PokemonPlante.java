package model;

public class PokemonPlante extends Pokemon {

	public PokemonPlante(String nom) {
		super(nom, TypePokemon.PLANTE);
	}

	@Override
	public void attaquer(Pokemon p) {
		this.log(" J'attaque " + p.getNom());
		p.subir(this);
	}

	@Override
	public void subir(Pokemon attaquant) {
		double multiplicateur = 1.0;
		String message = "";
		
		switch (attaquant.getType()) {
			case FEU:
				multiplicateur = 2.0;
				message = "C'est SUPER efficace !";
				break;
			case EAU: 
				multiplicateur = 0.5;
				message = "C'est peu efficace...";
				break;
			case PLANTE: 
				multiplicateur = 0.5;
				message = "C'est peu efficace...";
				break;
		}

		int degats = (int) (attaquant.getAtk() * multiplicateur);
		this.hp -= degats; 
		
		this.log(" " + message + " (" + attaquant.getType() + " vs " + this.getType() + ")");
		
		if (this.hp < 0) {
			this.hp = 0;
		}
	}
}