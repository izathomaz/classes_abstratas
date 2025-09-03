package classes_abstratas;

public abstract class Classe_veiculo {

	private String placa;
	private String modelo;
	private String cor;
	private int ano;

	public Classe_veiculo(String placa, String modelo, String cor, int ano) {
		this.placa = placa;
		this.modelo = modelo;
		this.cor = cor;
		this.ano = ano;
	}

	public abstract void acelerar();

	public abstract void frear();

	public abstract void virar();

	public abstract void ligar();
}
