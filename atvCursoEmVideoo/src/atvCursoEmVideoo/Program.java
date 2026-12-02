package atvCursoEmVideoo;

public class Program {

	public static void main(String[] args) {
		
		Video v[] = new Video[3];

		v[0] = new Video("Aula 1 poo");
		v[1] = new Video("Aula 12 php");
		v[2] = new Video("Aula 10 html");
		
		System.out.println(v[0].toString());
		
		Gafanhoto g[] = new Gafanhoto[2];
		
		g[0] = new Gafanhoto("Jubileu", 22, "M", "juba");
		
		System.out.println(g[0].toString());
		
		Visualizacao vis = new Visualizacao(g[0], v[0]);
		vis.avaliar();
		System.out.println(vis.toString());
		
		Visualizacao visu = new Visualizacao(g[0], v[1]);
		visu.avaliar(87.0f);
		System.out.println(visu.toString());
	}

}
