package classes_abstratas;

public class Tigre extends Classe_animal {

	public Tigre(String nome, String raca, String sexo, int idade) {
		super(nome, raca, sexo, idade);
	}

	@Override
	public void dormir() {
		System.out.println("O Tigrinho está dormindo!");
	}

	@Override
	public void caminhar() {
		System.out.println("O Tigrinho está caminhando!");
	}

	@Override
	public void correr() {
		System.out.println("O Tigrinho está correndo!");
	}

	@Override
	public void som() {
		System.out.println("O Tigrinho está rugindo!");
	}
}
