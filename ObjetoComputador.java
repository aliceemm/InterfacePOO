package aula_interface;

public class ObjetoComputador {

	public static void main(String[] args) {
		ComputadorGame objetoComputadorGame1 = new ComputadorGame();
		ComputadorGame objetoComputadorGame2 = new ComputadorGame();
		ComputadorGame objetoComputadorGame3 = new ComputadorGame();
		ComputadorHome objetoComputadorHome1 = new ComputadorHome();
		ComputadorHome objetoComputadorHome2 = new ComputadorHome();
		ComputadorHome objetoComputadorHome3 = new ComputadorHome();

		System.out.println("Computador Game:");
		objetoComputadorGame1.desligar();
		objetoComputadorGame2.carregandoSistema();
		objetoComputadorGame3.ligar();
		System.out.println("Computador Home:");
		objetoComputadorHome1.desligar();
		objetoComputadorHome2.carregandoSistema();
		objetoComputadorHome3.ligar();

	}

}
