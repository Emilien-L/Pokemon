package app;

import model.PokemonEau;
import model.PokemonFeu;
import model.PokemonPlante;
import model.Pokemon;

public class MainTest {

	public static void main(String[] args) {
		System.out.println("\n--- TEST POKEMON TYPES --- \n");
		testPokemonTypes();
	}

	private static void testPokemonTypes() {
		Pokemon eau = new PokemonEau("Carapuce");
		Pokemon feu = new PokemonFeu("Salamèche");
		Pokemon plante = new PokemonPlante("Bulbizarre");

		eau.log("\n" + eau.toString());
		feu.log("\n" + feu.toString());
		plante.log("\n" + plante.toString());

		System.out.println("\n--- QUE LE COMBAT COMMENCE ! ---");

		eau.attaquer(feu);
		if (feu.isKO()) {
			eau.log(" " + feu.getNom() + " est KO !");
		}

		feu.attaquer(plante);
		if (plante.isKO()) {
			feu.log(" " + plante.getNom() + " est KO !");
		}
		
		plante.attaquer(eau);
		if (eau.isKO()) {
			plante.log(" " + eau.getNom() + " est KO !");
		}
		
		System.out.println("\n--- FIN DU PREMIER TOUR ---");

		eau.log("\n" + eau.toString());
		feu.log("\n" + feu.toString());
		plante.log("\n" + plante.toString());
		
		System.out.println("\n--- SOINS AU CENTRE POKEMON ---");
		feu.log(" Je vais me soigner !");
		feu.soigner();
		feu.log("\n" + feu.toString());
	}
}