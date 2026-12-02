package atv4;

public class Program {

	public static void main(String[] args) {
		
		Pessoa joao = new Pessoa("Joao", 22, "Masc");
		Livro l1 = new Livro("O alquimista", "Paulo coelho", 159, joao);
		l1.status();
	}

}
