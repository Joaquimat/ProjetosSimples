package projetosSimples.calculadora;

public class Calculadora {



    public double soma(double n1, double n2){
        return n1 + n2;
    }

    public double sub(double n1, double n2){
        return n1 - n2;
    }

    public double mult(double n1, double n2){
        return n1 * n2;
    }

    public double div(double n1, double n2){
        if (n2 == 0){
            throw new IllegalArgumentException(("divisao por xero nao é permiteida"));
        }else {
            return n1/n2;
        }
    }
}
