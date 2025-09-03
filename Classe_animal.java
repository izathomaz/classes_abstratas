package classes_abstratas;

public abstract class Classe_animal {

	private String nome;
	private String raca;
	private String sexo;
	private int idade;

	public Classe_animal(String nome, String raca, String sexo, int idade) {
		this.nome = nome;
		this.raca = raca;
		this.sexo = sexo;
		this.idade = idade;
	}

	public abstract void dormir();

	public abstract void caminhar();

	public abstract void correr();

	public abstract void som();
}
