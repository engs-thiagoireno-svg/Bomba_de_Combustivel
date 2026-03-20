package Att_10;

public class Main {
    
    public static void main(String[] args) {

        BombaCombustivel b = new BombaCombustivel("Gasolina", 5.0, 100);

        b.mostrarCombustivel();

        b.abastecerPorValor(50); 
        b.mostrarCombustivel();

        b.abastecerPorLitro(10); 
        b.mostrarCombustivel();

        b.abastecerPorLitro(200); 
    }
}