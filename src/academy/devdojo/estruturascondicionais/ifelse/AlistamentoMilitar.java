package academy.devdojo.estruturascondicionais.ifelse;

import java.util.Scanner;

public class AlistamentoMilitar {
    static void main() {
        Scanner inputData = new Scanner(System.in);
        System.out.println("Insira o seu sexo como M ou F: ");
        String maleOrFemale = inputData.next();
        System.out.println("Digite a sua idade: ");
        int idade = inputData.nextInt();
        if (maleOrFemale.equalsIgnoreCase("M") && idade >= 18 ){
            System.out.println("alistamento obrigatório");
        } else if ((maleOrFemale.equalsIgnoreCase("M") || maleOrFemale.equalsIgnoreCase("F")) && idade < 18){
            System.out.println("alistamento não permitido");
        } else if (idade >=18){
            System.out.println("Voce gostaria de se alistar?");
            String answer = inputData.next();
        }
    }
}
/*
Como secretário de alistamento militar eu gostaria que meu sistema aceitasse os seguintes parâmetros
para que eu possa agilizar o processo de cadastramento:
sexo, sendo válido apenas M ou F e idade.
Se o sexo for M e a idade for maior ou igual a 18 o sistema deve imprimir alistamento obrigatório
se o sexo for M e a idade for menor que 18 o sistema deve imprimir, alistament não permitido
se o sexo for F e a idade for maior igual a 18 o sistema deve perguntar se a pessoa deseja se alistar
se o sexo for F e a idade for menor que 18 o sistema deve imprimir alistamento não permitido

RESULTADO: O William fez com char sexo = 'M', int idade = 18; ou seja, n teve o input e tb fez a var sexo como um caractere
mas de resto ta =, ent ta ok
 */