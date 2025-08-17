package org.example;

public class FreteService {
    public static void main(String[] args) {
        System.out.println("Aula 1 - Teste de Software");

        double hamburguer = 39.99;
        double batata = 19.99;
        double refrigerante = 12.50;

        double subtotal = hamburguer + batata + refrigerante;
        double distanciaKm = 4.0;

        double frete = calcularFrete(subtotal, distanciaKm);
        double total = subtotal + frete;

        System.out.println("Subtotal: R$ " + subtotal);
        System.out.println("Frete: R$ " + frete);
        System.out.println("Total: R$ " + total);
    }

    public static double calcularFrete(double subtotal, double distanciaKm) {
        if (subtotal >= 100.0) {
            return 0.0;
        }
        if (distanciaKm <= 3.0) {
            return 6.99;
        } else if (distanciaKm <= 6.0) {
            return 9.99;
        } else {
            return 14.99;
        }
    }
}
