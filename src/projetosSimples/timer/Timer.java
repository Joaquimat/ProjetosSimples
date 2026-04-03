package projetosSimples.timer;

public class Timer {
    public static void main(String[] args) {
        int segundos = 0;

        for (int i = 0; i < 1; i++) { // altere para definir o tempoo
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            segundos++;
            System.out.println("Tempo: " + segundos + " segundos");

        }
    }
}
