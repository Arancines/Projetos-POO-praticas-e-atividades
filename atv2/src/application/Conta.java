package application;

public class Conta {

	private float saldo;
	private String status;
	protected String tipo;
	private String dono;
	public int numConta;
	
	
	public Conta(String tipo, String dono, int numConta) {
	
		this.tipo = tipo;
		this.dono = dono;
		this.numConta = numConta;
	}
	
	
	public void abrirConta() {
		this.status = "aberta";
		System.out.println("Conta aberta");
		
		if(this.tipo.equals("cc")) {
			this.saldo = 50;
		}
		else {
			this.saldo = 150;
		}
	}
	
	public void fecharConta() {
		if(saldo > 0) {
			System.out.println("Tem saldo, precisa zerar!");
			System.out.println("Saldo: " + this.getSaldo());
		}
		else {
			System.out.println("Encerrada");
			this.status = "encerrada";
		}
	}
	
	public void depositar(int d) {
		this.saldo += d;
		System.out.println("dep feito");
	}
	
	public void sacar(int s) {
		this.saldo -= s;
		System.out.println("saque feito");
	}
	
	public void mensalidade() {
		if(this.tipo.equals("cc")) {
			this.saldo -= 12;
		}
		else {
			this.saldo -= 20;
		}
	}
	
	
	public float getSaldo() {
		return saldo;
	}
	public void setSaldo(float saldo) {
		this.saldo = saldo;
	}
	
	
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	
	
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	
	
	public String getDono() {
		return dono;
	}
	public void setDono(String dono) {
		this.dono = dono;
	}
	
	
	public int getNumConta() {
		return numConta;
	}
	public void setNumConta(int numConta) {
		this.numConta = numConta;
	}
	
	
	public void status() {
		System.out.println("----------------------------");
		System.out.println("Num de conta: " + this.getNumConta());
		System.out.println("Titular: " + this.getDono());
		System.out.println("Status: " + this.getStatus());
		System.out.println("Tipo: " + this.getTipo());
		System.out.println("Saldo: " + this.getSaldo());
	}
	
	
}
