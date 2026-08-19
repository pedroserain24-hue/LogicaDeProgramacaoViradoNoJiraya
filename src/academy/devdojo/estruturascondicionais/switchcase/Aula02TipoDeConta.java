package academy.devdojo.estruturascondicionais.switchcase;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Aula02TipoDeConta {
    static void main() {
        Scanner inputData = new Scanner(System.in);
        System.out.println("Insira o tipo de conta: ");
        String tipoDeConta = inputData.next();
        switch (tipoDeConta) {
            case "CONTA_POUPANÇA":
                System.out.println("Conta Poupança com juros de 0.05%");
                break;
            case "CONTA_CORRENTE":
                System.out.println("Conta Corrente com juros de 0.02%");
                break;
            case "CONTA_INVESTIMENTO":
                System.out.println("Conta Investimento com juros de 0.05%");
                break;
            default:
                System.out.println("CONTA INEXISTENTE");
        }

    }
}

/*
como gerente, eu gostaria que meus usuários pudessem
digitar o tipo da conta e o sistema imprima qual a porcentagem de juros
que aquela conta irá oferecer. Com o intuito de agilizar o acesso as informações
Os tipos das contas são
CONTA_POUPANÇA 0.05%
CONTA_CORRENTE 0.02%
CONTA_INVESTIMENTO 0.1%
 */