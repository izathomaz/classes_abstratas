package classes_abstratas;

public class Leao extends Classe_animal {

	public Leao(String nome, String raca, String sexo, int idade) {
		super(nome, raca, sexo, idade);
	}

	@Override
	public void dormir() {
		System.out.println("O Leãozinho está dormindo!");
	}

	@Override
	public void caminhar() {
		System.out.println("O Leãozinho  está caminhando!");
	}

	@Override
	public void correr() {
		System.out.println("O Leãozinho está correndo!");
	}

	@Override
	public void som() {
		System.out.println("O Leãozinho está rugindo!");
	}
}
