public class Carro {
	public String modelo;
	public int ano;
	public String marca;
	public double velocidadeMaxima;
	public int tamanhoTanque;

	public void acelerar(double velocidade) {
		System.out.println("Acelerar...");
		velocidade += 10 ;
	}

	public void frear (double velocidade){
		System.out.println("Frear...");
		velocidade -= 10 ;
	}

	public void ligarRadio (){
		System.out.println("Selecione a musica");
	}
	
	public static void main(String[] args){
	Carro Carro1 = new Carro();
	Carro Carro2 = new Carro();

	Carro1.modelo = "Corolla";
	Carro1.ano = 2005;
	Carro1.velocidadeMaxima = 180;

	Carro2.marca = "Hyundai";
	Carro2.ano = 2024;
	Carro2.velocidadeMaxima = 220;

	Carro1.acelerar(100);
	Carro2.acelerar(120);
	Carro2.frear(120);

	System.out.println("Carro 1: " + Carro1.modelo + ", " + Carro1.ano + ", " + Carro1.velocidadeMaxima);
	System.out.println("Carro 2: " + Carro2.marca + ", " + Carro2.ano + ", " + Carro2.velocidadeMaxima);
	}

	
	
}