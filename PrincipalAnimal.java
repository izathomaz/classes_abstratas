package classes_abstratas;

public class PrincipalAnimal {

	public static void main(String[] Args) {

		Lobo lobinho = new Lobo("Lobinho", "cinza", "fêmea", 2);
		lobinho.dormir();
		lobinho.caminhar();
		lobinho.correr();
		lobinho.som();

		System.out.println(" ");

		Leao leaozinho = new Leao("Leãozinho", "dourado", "macho", 5);
		leaozinho.dormir();
		leaozinho.caminhar();
		leaozinho.correr();
		leaozinho.som();

		System.out.println(" ");

		Tigre tigrinho = new Tigre("Tigrinho", "", "fêmea", 4);
		tigrinho.dormir();
		tigrinho.caminhar();
		tigrinho.correr();
		tigrinho.som();

		System.out.println(" ");

		Cachorro cachorrinho = new Cachorro("Cachorrinho", "caramelo", "macho", 1);
		cachorrinho.dormir();
		cachorrinho.caminhar();
		cachorrinho.correr();
		cachorrinho.som();

		System.out.println(" ");

		Gato gatinho = new Gato("Gatinho", "cinza", "macho", 3);
		gatinho.dormir();
		gatinho.caminhar();
		gatinho.correr();
		gatinho.som();

		System.out.println(" ");

	}
}
