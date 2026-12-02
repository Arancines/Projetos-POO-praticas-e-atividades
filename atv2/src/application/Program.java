package application;

public class Program {

	public static void main(String[] args) {
		
		Conta jubileu = new Conta("cc", "Jubileu", 123456);
		jubileu.abrirConta();
		jubileu.sacar(50);
		jubileu.fecharConta();
		
		
		Conta creusa = new Conta("cp", "Creusa", 6543231);
		creusa.abrirConta();
		creusa.depositar(10);
		creusa.mensalidade();
		
		
		
		jubileu.status();
		creusa.status();
		
	}

}
