package atvHenranca;

public class ProjetoPessoas {

	public static void main(String[] args) {
		
		
		Aluno p2 = new Aluno();
		Professor p3 = new Professor();
		Funcionario p4 = new Funcionario();
		
		
		p2.setNome("Maria");
		p3.setNome("Claudio");
		p4.setNome("Fabiana");
		
		p2.setSexo("F");
		p2.setIdade(18);
		p2.setCurso("iNFORMATICA");
		p3.setSalario(2500.75f);
		p4.setSetor("Estoque");
	
		
		System.out.println(p2.toString());
		System.out.println(p3.toString());
		System.out.println(p4.toString());
		
		
	}

}
