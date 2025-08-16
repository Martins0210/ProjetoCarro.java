public class Principal {
    public static void main(String[] args) {
        // 1. Criando dois objetos da classe Carro
        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        // Definindo atributos do carro1
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2020;

        // Definindo atributos do carro2
        carro2.marca = "Honda";
        carro2.modelo = "Civic";
        carro2.ano = 2018;

        // Mostrando informações originais
        System.out.println("=== Carro 1 ===");
        carro1.mostrarInfo();
        System.out.println("\n=== Carro 2 ===");
        carro2.mostrarInfo();

        // 2. Alterando atributos do carro2
        carro2.marca = "Chevrolet";
        carro2.modelo = "Onix";
        carro2.ano = 2022;

        // 3. Mostrando valores modificados
        System.out.println("\n=== Carro 2 (após alterações) ===");
        carro2.mostrarInfo();

        // 4. Chamando métodos da classe
        System.out.println("\nLigando os carros...");
        carro1.ligar();
        carro2.ligar();
    }
}
