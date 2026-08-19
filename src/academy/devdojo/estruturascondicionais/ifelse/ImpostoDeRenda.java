package academy.devdojo.estruturascondicionais.ifelse;

public class ImpostoDeRenda {
    static void main() {
        double salario = 1200D;
        if (salario <= 1903.98) {
            System.out.println("ISENTO");
        } else if (salario >= 1903.99 && salario <= 2826.65) {
            System.out.println("7.5% " + (salario * 0.075));
        } else if (salario >= 2826.66 && salario <= 3751.05) {
            System.out.println("15% " + (salario * 0.15));
        } else if (salario >= 3751.06 && salario <= 4664) {
            System.out.println("22.5% " + (salario * 0.225));
        } else {              //aqui é redundante usar 'else if', pq ja esgotamos todas as condições
            System.out.println("27.5% " + (salario * 0.275));
        }
    }
}
