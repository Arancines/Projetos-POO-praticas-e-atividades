package atv4;

public class Livro implements Publicacao {

	private String titulo;
	private String autor;
	private int totPaginas;
	private boolean aberto;
	private Pessoa leitor;
	
	
	
	
	
	public Livro(String titulo, String autor, int totPaginas, Pessoa leitor) {
		super();
		this.titulo = titulo;
		this.autor = autor;
		this.totPaginas = totPaginas;
		this.aberto = false;
		this.leitor = leitor;
	}


	public void status() {
		System.out.println("---- INFORMAÇÕES ----");
		System.out.println("Livro: " + getTitulo());
		System.out.println("Autor: " + getAutor());
		System.out.println("Total de paginas: " + getTotPaginas());
		System.out.println("Leitor: " + leitor.getNome());
		System.out.println("Esta aberto ? " + getAberto());
	}

	
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}





	public String getAutor() {
		return autor;
	}
	public void setAutor(String autor) {
		this.autor = autor;
	}





	public int getTotPaginas() {
		return totPaginas;
	}
	public void setTotPaginas(int totPaginas) {
		this.totPaginas = totPaginas;
	}





	public boolean getAberto() {
		return aberto;
	}
	public void setAberto(boolean aberto) {
		this.aberto = aberto;
	}





	public String getLeitor() {
		return leitor;
	}
	public void setLeitor(String leitor) {
		this.leitor = leitor;
	}





	@Override
	public void abrir() {
		setAberto = true;
	}

	@Override
	public void fechar() {
		setAberto = false;
	}

	@Override
	public void folhear() {
		setTotPaginas((getTotPaginas)+10);
	}

	@Override
	public void avancarPag() {
		setTotPaginas((getTotPaginas)+1);
	}

	@Override
	public void voltarPag() {
		setTotPaginas((getTotPaginas)-1);
	}

}
