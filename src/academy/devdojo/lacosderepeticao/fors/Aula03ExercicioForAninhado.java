package academy.devdojo.lacosderepeticao.fors;

import java.util.Scanner;

public class Aula03ExercicioForAninhado {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        int num1 = scanner.nextInt();
        System.out.println("Digite o segundo número: ");
        int num2 = scanner.nextInt();
        for (int i = 1; i <= 10 ; i++) {
            if (i == num1){
                System.out.println(i * num2);
            }
        }
    }
}
/*
Eu como usuário gostaria de um sistema que fizesse automaticamente
a tabuada de 1 a 10
 */