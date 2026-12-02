package atvPolimorfirmo1;

public class Peixe extends Animal {
	
	private String corEscama;
	

	@Override
	public void locomover() {
		System.out.println("Nadando");
	}

	@Override
	public void alimentar() {
		System.out.println("Comendo substancias");
	}

	@Override
	public void emitirSom() {
		System.out.println("Peixei n faz som");
	}
	
	public void soltandoBolhas() {
		System.out.println("Soltando bolhas");
	}

	public String getCorEscama() {
		return corEscama;
	}

	public void setCorEscama(String corEscama) {
		this.corEscama = corEscama;
	}

	
}
