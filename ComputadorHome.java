package aula_interface;

public class ComputadorHome implements Computador {
	@Override
	public void ligar() {
		System.out.println("O computador está ligado!");
	}

	@Override
	public void reiniciar() {
		System.out.println("O computador está reiniciando!");
	}

	@Override
	public void desligar() {
		System.out.println("O computador está sendo desligado!");
	}

	@Override
	public void carregandoSistema() {
		System.out.println("O computador está carregando o sistema!");
	}

}
