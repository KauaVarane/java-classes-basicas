public class Celular {
    public String modelo;
    public int capacidadeMemoria;
    public String sistemaOperacional;
    public String cor;
    public int duracaoBateria;

    public void ligar() {
        System.out.println("Ligando...");
    }

    public void conectarWifi() {
        System.out.println("Conectando wifi...");
    }

    public void instalarApps() {
        System.out.println("Fazendo download");
    }

    public static void main(String[] args) {
        Celular cel1 = new Celular();
        Celular cel2 = new Celular();

        cel1.modelo = "iPhone 15";
        cel1.capacidadeMemoria = 128;
        cel1.sistemaOperacional = "iOS";
        cel1.cor = "Preto";
        cel1.duracaoBateria = 20;

        cel2.modelo = "Galaxy S24";
        cel2.capacidadeMemoria = 256;
        cel2.sistemaOperacional = "Android";
        cel2.cor = "Azul";
        cel2.duracaoBateria = 28;

        cel1.cor = "Branco";
        cel2.capacidadeMemoria = 512;

        cel1.ligar();
        cel2.conectarWifi();
        cel1.instalarApps();
    }
}   