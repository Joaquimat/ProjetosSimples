package projetosSimples.calculadora;

import java.util.Scanner;

public class CalculadoraService {
    public static void main(String[] args) {

        Scanner ler = new Scanner(System.in);
        double resultado= 0;
        Calculadora calculadora = new Calculadora();

        System.out.println("calculadora");
        System.out.println("digite o primeiro numero");
        double n1 = ler.nextDouble();
        System.out.println("digite o segundo numero");
        double n2 = ler.nextDouble();
        System.out.println("digite a operação desejada");
        String op = ler.next();


       switch (op){
           case "+":
                resultado = calculadora.soma(n1,n2);
                break;

              case "-":
                resultado = calculadora.sub(n1,n2);
                break;

              case "*":
                resultado = calculadora.mult(n1,n2);
                break;

              case "/":
                if (n2 == 0){
                    System.out.println("divisao por xero nao é permiteida");
                    return;
                }else {
                    resultado = calculadora.div(n1,n2);
                }
                break;

              default:
                System.out.println("operação invalida");
                return;
       }

        System.out.println("resultado: " + resultado);

    }
}
