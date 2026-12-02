package atvPolimorfirmo1;

public class Cachorro extends Lobo {
	
	@Override
	public void emitirSom() {
		System.out.println("Au Au Au");
	}
	
	public void reagir(String frase) {
		if (frase.equals("Toma comida") || frase.equals("Ola")) {
			System.out.println("Abanar e latir");
		}
		else {
			System.out.println("Rosna");
		}
	}
	public void reagir(int hora, int min) {
		if (hora < 12) {
			System.out.println("Abanar");
		}
		else if (hora >= 18) {
			System.out.println("ignorar");
		}
		else {
			System.out.println("Abanar e latir");
		}
	}
	public void reagir(boolean dono) {
		if (dono) {
			System.out.println("Abanar");
		}
		else {
			System.out.println("Rosna");
		}
	}
	public void reagir(int idade, float peso) {
		if (idade < 5) {
			if (peso < 10) {
			System.out.println("Abanar e latir");
		}
			else {
				System.out.println("Rosna");
			}
	}
		else {
			System.out.println("Latindo e Rosna");
		}
	}
	
	
}
