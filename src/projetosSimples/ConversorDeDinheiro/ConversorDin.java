package projetosSimples.ConversorDeDinheiro;

import java.util.Scanner;

public class ConversorDin {
    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);

        System.out.println("qual moeda voce quer converter? (dolar, euro, libra, iene, real)");
        String moeda = ler.next();


        if (moeda.equals("dolar") || moeda.equals("euro") || moeda.equals("libra") || moeda.equals("iene") || moeda.equals("real")) {
            System.out.println("moeda valida");
        } else {
            System.out.println("moeda invalida");
            return;
        }

        System.out.println("qual valor voce quer converter?");
        double valor = ler.nextDouble();

        if (valor > 0) {
            System.out.println("valor valido");
        } else {
            System.out.println("valor invalido");
            return;
        }

        System.out.println("para qual moeda voce quer converter? (dolar, euro, libra, iene, real)");
        String moedaDestino = ler.next();


        if (moedaDestino.equals("dolar") || moedaDestino.equals("euro") || moedaDestino.equals("libra") || moedaDestino.equals("iene") || moedaDestino.equals("real")) {
            System.out.println("moeda valida");
        } else {
            System.out.println("moeda invalida");
            return;
        }

        switch (moeda) {
            case "dolar":
                if (moedaDestino.equals("euro")) {
                    System.out.println("valor convertido: " + valor * 0.85);
                } else if (moedaDestino.equals("libra")) {
                    System.out.println("valor convertido: " + valor * 0.75);
                } else if (moedaDestino.equals("iene")) {
                    System.out.println("valor convertido: " + valor * 110);
                } else if (moedaDestino.equals("real")) {
                    System.out.println("valor convertido: " + valor * 5);
                } else {
                    System.out.println("valor convertido: " + valor);
                }
                break;
            case "euro":
                if (moedaDestino.equals("dolar")) {
                    System.out.println("valor convertido: " + valor * 1.18);
                } else if (moedaDestino.equals("libra")) {
                    System.out.println("valor convertido: " + valor * 0.88);
                } else if (moedaDestino.equals("iene")) {
                    System.out.println("valor convertido: " + valor * 129);
                } else if (moedaDestino.equals("real")) {
                    System.out.println("valor convertido: " + valor * 6);
                } else {
                    System.out.println("valor convertido: " + valor);
                }
                break;
            case "libra":
                if (moedaDestino.equals("dolar")) {
                    System.out.println("valor convertido: " + valor * 1.33);
                } else if (moedaDestino.equals("euro")) {
                    System.out.println("valor convertido: " + valor * 1.14);
                } else if (moedaDestino.equals("iene")) {
                    System.out.println("valor convertido: " + valor * 150);
                } else if (moedaDestino.equals("real")) {
                    System.out.println("valor convertido: " + valor * 7);
                } else {
                    System.out.println("valor convertido: " + valor);
                }
                break;
            case "iene":
                if (moedaDestino.equals("dolar")) {
                    System.out.println("valor convertido: " + valor * 0.0091);
                } else if (moedaDestino.equals("euro")) {
                    System.out.println("valor convertido: " + valor * 0.0077);
                } else if (moedaDestino.equals("libra")) {
                    System.out.println("valor convertido: " + valor * 0.0067);
                } else if (moedaDestino.equals("real")) {
                    System.out.println("valor convertido: " + valor * 0.045);
                } else {
                    System.out.println("valor convertido: " + valor);
                }
                break;
            case "real":
                if (moedaDestino.equals("dolar")) {
                    System.out.println("valor convertido: " + valor * 0.20);
                } else if (moedaDestino.equals("euro")) {
                    System.out.println("valor convertido: " + valor * 0.17);
                } else if (moedaDestino.equals("libra")) {
                    System.out.println("valor convertido: " + valor * 0.14);
                } else if (moedaDestino.equals("iene")) {
                    System.out.println("valor convertido: " + valor * 22);
                } else {
                    System.out.println("valor convertido: " + valor);
                }
                break;
        }
    }
}
