
public class Computador {
	public String processador;
	public int memoriaRamGB;
	public int armazenamento;
	public String sistemaOperacional;
	public String placaDeVideo;

	public void ligar() {
		System.out.println("Ligando computador...");
	}

	public void reiniciar() {
		System.out.println("Reiniciando computador...");
	}

	public void executarPrograma(String programa) {
		System.out.println(programa + " Foi aberto");
	}

	public static void main(String[] args) {
		Computador pc1 = new Computador();
		Computador pc2 = new Computador();

		pc1.processador = "Intel";
		pc1.memoriaRamGB = 4;
		pc1.armazenamento = 500;
		pc1.sistemaOperacional = "Linux";
		pc1.placaDeVideo = "Intel graphics";

		pc2.processador = "AMD";
		pc2.memoriaRamGB = 16;
		pc2.armazenamento = 500;
		pc2.sistemaOperacional = "Windows";
		pc2.placaDeVideo = "Nvidia";

		pc1.executarPrograma("Chrome");
		pc2.executarPrograma("Brave");

		System.out.println(pc1.armazenamento + " GB de armazenamento, " + pc1.memoriaRamGB + " GB de memória RAM, " + pc1.processador + ", " + pc1.sistemaOperacional + ", " + pc1.placaDeVideo);
		System.out.println(pc2.armazenamento + " GB de armazenamento, " + pc2.memoriaRamGB + " GB de memória RAM, " + pc2.processador + ", " + pc2.sistemaOperacional + ", " + pc2.placaDeVideo);

	}

}