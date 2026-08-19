package academy.devdojo.estruturascondicionais.ifelse;

import java.util.Scanner;

/*
Eu como usuario gostaria de ter o nome e a idade de participantes de
um torneio de natação e que o sistema imprimisse da seguinte forma
Menor que 10 anos: <nome> participará da categoria Infantil
Entre 11 e 15 anos: <nome> participará da categoria Juvenil
Entre 16 e 19 anos: <nome> participará da categoria Pré-adulto
Acima de 20 anos: <nome> oarticipará da categoria Adulto
Para que eu possa rapidamente classificar todos os participantes
 */
public class TorneioDeNatacao {
    static void main() {
        Scanner leituraDados = new Scanner(System.in);
        System.out.println("Digite o seu nome: ");
        String nome = leituraDados.next();
        System.out.println("Digite a sua idade: ");
        int idade = leituraDados.nextInt();
        if (idade < 11){
            System.out.println(nome + " participara da categoria Infantil");
        } else if ( idade >= 11 && idade <= 15) {
            System.out.println(nome + " participara da categoria Juvenil");
        } else if (idade >= 16 && idade <= 19){
            System.out.println(nome + " participara da categoria Pré-Adulto");
        } else {
            System.out.println(nome + " participara da categoria Adulto");
        }
    }
}
 /* String nome2 = null;
        nome = "";
        if (nome2 == null || nome2 == ""){}
*/