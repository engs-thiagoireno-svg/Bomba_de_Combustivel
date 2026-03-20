package Att_10;

public class BombaCombustivel {
    
    String tipoCombustivel;
    double valorLitro;
    double quantidadeCombustivel;

    public BombaCombustivel(String tipoCombustivel, double valorLitro, double quantidadeCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
        this.valorLitro = valorLitro;
        this.quantidadeCombustivel = quantidadeCombustivel;
    }

    public void abastecerPorValor(double valor) {

        double litros = valor / valorLitro;

        if (litros <= quantidadeCombustivel) {
            quantidadeCombustivel -= litros;
            System.out.println("Abastecido: " + litros + " litros");
        } else {
            System.out.println("Combustível insuficiente na bomba");
        }
    }

    public void abastecerPorLitro(double litros) {

        if (litros <= quantidadeCombustivel) {
            double valor = litros * valorLitro;
            quantidadeCombustivel -= litros;

            System.out.println("Valor a pagar: R$ " + valor);
        } else {
            System.out.println("Combustível insuficiente na bomba");
        }
    }

    public void mostrarCombustivel() {
        System.out.println("Restante na bomba: " + quantidadeCombustivel + " litros");
    }
}