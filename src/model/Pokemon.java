package model;

import java.util.Random;

public abstract class Pokemon {

	private String nom;
	protected int hp;
	private int atk;
	private int niveau;
	private static int niveauMax = 10;
	private TypePokemon type;
	private static java.util.Random random = new Random();
	
	
	public Pokemon(String nom, TypePokemon type) {
		this.nom = nom;
		this.type = type;
		
		this.niveau = random.nextInt(niveauMax) + 1;
		this.hp = 2 * this.niveau;
		this.atk = (this.niveau/2) + 1;
	}


	public String getNom() {
		return nom;
	}

	public int getHp() {
		return hp;
	}

	public int getAtk() {
		return atk;
	}

	public int getNiveau() {
		return niveau;
	}

	public TypePokemon getType() {
		return type;
	}
	
	public boolean isKO() {
		return this.hp == 0;
	}
	
	public void soigner() {
		this.hp = 2 * this.niveau;
	}

	public abstract void attaquer(Pokemon p);	
	public abstract void subir(Pokemon p);
	
	public String toString() {
		return "Je m'appelle : " + this.nom
				+ " je suis de niveau " + this.niveau 
				+ " j'ai " + this.hp + " points de vie "
				+ " mon attaque de base est de " + this.atk
				+ " je suis de type " + this.type;
	}
	
	private String prefix() {
		return "[Pokemon " + this.nom + "]";
	}
	
	public void log(String msg) {
		System.out.println(this.prefix() + msg); 
	}
}
