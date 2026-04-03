package projetosSimples.jogoAdivinha;

import java.util.Scanner;

public class JogoAdivinha {
    public static void main(String[] args) {

        int numeroSorteado = (int) (Math.random() * 100);
        double numeroEscolhido;
        int tentativas = 5;

        Scanner ler = new Scanner(System.in);

        System.out.println("jogo de adivinhas o numero");
        System.out.println("voce tem 5 tentativas");
        boolean acerto = false;

        while (tentativas > 0) {
            System.out.println("tentativa " + (tentativas--));
            System.out.println("digite o número que voce acha que é o correto");
            numeroEscolhido = ler.nextDouble();


            if (numeroEscolhido > numeroSorteado) {
                System.out.println("muito alto, tente novamente");
            } else if (numeroEscolhido < numeroSorteado) {
                System.out.println("muit baixo, tente novamente");
            } else if (numeroEscolhido == numeroSorteado) {
                System.out.println("voce acertou parabens");
                acerto = true;
                break;
            }
        }
        if (!acerto) {
            System.out.println("voce perdeu, o numero era " + numeroSorteado);
        }
    }
}
