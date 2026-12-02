package atvPolimorfirmo1;

public class Program {

	public static void main(String[] args) {
		
		Mamifero m = new Mamifero();
		Reptil r = new Reptil();
		Peixe p = new Peixe();
		Ave a = new Ave();
		
		Canguru c = new Canguru();
		Cachorro k = new Cachorro();
		Cobra s = new Cobra();
		Tartaruga t = new Tartaruga();
		Arara e = new Arara();
		PeixeDourado pd = new PeixeDourado();
		
		c.locomover();
		k.locomover(); //mesma chamada resultados diferentes isso q é polimorfismo
		
		m.setPeso(35.3f);
		m.setCorPelo("Marrom");
		m.alimentar();
		m.emitirSom();
		
		k.reagir("Ola");
		k.reagir(19,00);
		k.reagir(true);
		k.emitirSom();
		k.reagir(17, 4.5f);
		k.reagir(false);
		k.reagir(2, 12.5f);
		
		
		
		
	}

}
