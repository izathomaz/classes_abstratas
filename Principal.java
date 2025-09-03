package classes_abstratas;

public class Principal {
	public static void main(String[] Args) {

		Classe_carros ferrari = new Classe_carros("00000", "F1", "Vermelho", 2023);
		ferrari.acelerar();
		ferrari.frear();
		ferrari.virar();
		ferrari.ligar();

		System.out.println(" ");

		Classe_onibus marcopolo = new Classe_onibus("00000", "F1", "Vermelho", 2023);
		marcopolo.acelerar();
		marcopolo.frear();
		marcopolo.virar();
		marcopolo.ligar();
	}

}
