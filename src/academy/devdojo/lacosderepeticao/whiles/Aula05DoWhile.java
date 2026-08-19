package academy.devdojo.lacosderepeticao.whiles;

import java.util.Scanner;

public class Aula05DoWhile {
    static void main() {
        int desejaContinuar = 1;
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("PLAYER 1: Digite um numero de 1 a 10");
            int num1 = scanner.nextInt();
            System.out.println("PLAYER 2: Digite um numero de 1 a 10");
            int num2 = scanner.nextInt();
            System.out.println("Acertou "+(num1 == num2));
            System.out.println("----------------------------");
            System.out.println("Deseja continuar jogando?");
            System.out.println("1.Sim");
            System.out.println("2.Não");
            desejaContinuar = scanner.nextInt();
        }while (desejaContinuar == 1);

    }
}
/* o pedaço de codigo do do ate o while vai ser
executado independente da condição ser true ou false
]
vamos agr fazer um exerciciozinho onde vamos receber
2 numeros e verificar se sao iguais, mas depois do primeiro
precisamos saber se o usuario quer continuar
 */