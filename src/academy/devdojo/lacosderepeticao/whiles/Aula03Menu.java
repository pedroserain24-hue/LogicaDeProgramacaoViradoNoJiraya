package academy.devdojo.lacosderepeticao.whiles;

import java.util.Scanner;

public class Aula03Menu {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Digite um número desejado: ");
        int numero = teclado.nextInt();
        while (numero != 3) {
            System.out.println("1. Calcular Imposto");
            System.out.println("2. Depositar Salário");
            System.out.println("3. Sair");
            System.out.println("Digite sua opção");
            numero = teclado.nextInt();


        }
        System.out.println("Programa encerrado");
    }

}

/* Como usuário eu gostaria de  de ter um menu visual  que seja navegável através de números.
O menu deve ser exibido da seguinte forma

1. Calcular Imposto
2. Depositar Salário
3. Sair

O menu deve ficar disponível enquanto eu não digitar o número 3.
Dessa forma o sistema ficará em execução, evitando ter que ser reiniciado a cada operação.
*/