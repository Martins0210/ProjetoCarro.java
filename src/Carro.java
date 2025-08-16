public class Carro {
    // Atributos
    String marca;
    String modelo;
    int ano;

    // Método para mostrar informações do carro
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

    // Método para ligar o carro
    public void ligar() {
        System.out.println("O carro " + modelo + " está ligado!");
    }
}
