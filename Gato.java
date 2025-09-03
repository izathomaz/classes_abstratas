package classes_abstratas;

public class Gato extends Classe_animal {

	public Gato(String nome, String raca, String sexo, int idade) {
		super(nome, raca, sexo, idade);
	}

	@Override
	public void dormir() {
		System.out.println("O Gatinho está dormindo!");
	}

	@Override
	public void caminhar() {
		System.out.println("O Gatinho está caminhando!");
	}

	@Override
	public void correr() {
		System.out.println("O Gatinho está correndo!");
	}

	@Override
	public void som() {
		System.out.println("O Gatinho está rugindo!");
	}
}
