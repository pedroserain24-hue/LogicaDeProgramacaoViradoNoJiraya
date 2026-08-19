package academy.devdojo.variaveis;

import java.util.Scanner;

public class RecebendoDadosDoTeclado {
    static void main() {
        Scanner teclado = new Scanner(System.in); // precisa dessa sintaxe aqui
        System.out.println("Digite o seu nome: ");
        // teclado.next(); => pra atribuir o que voce digitar a uma variavel, segue
        String nome = teclado.next();
        System.out.println("Digite a sua idade: ");
        int idade = teclado.nextInt();
        System.out.println("O nome digitado foi: "+nome);
        System.out.println("A idade digitada foi: "+idade);
    }
}
