package classes_abstratas;

public class Cachorro extends Classe_animal {

	public Cachorro(String nome, String raca, String sexo, int idade) {
		super(nome, raca, sexo, idade);
	}

	@Override
	public void dormir() {
		System.out.println("O Cachorrinho está dormindo!");
	}

	@Override
	public void caminhar() {
		System.out.println("O Cachorrinho está caminhando!");
	}

	@Override
	public void correr() {
		System.out.println("O Cachorrinho está correndo!");
	}

	@Override
	public void som() {
		System.out.println("O Cachorrinho está latindo!");
	}
}
