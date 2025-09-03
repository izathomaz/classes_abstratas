package classes_abstratas;

public class Lobo extends Classe_animal {

	public Lobo(String nome, String raca, String sexo, int idade) {
		super(nome, raca, sexo, idade);
	}

	@Override
	public void dormir() {
		System.out.println("O Lobinho está dormindo!");
	}

	@Override
	public void caminhar() {
		System.out.println("O Lobinho está caminhando!");
	}

	@Override
	public void correr() {
		System.out.println("O Lobinho está correndo!");
	}

	@Override
	public void som() {
		System.out.println("O Lobinho está uivando!");
	}
}
