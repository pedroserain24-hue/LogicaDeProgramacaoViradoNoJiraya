package academy.devdojo.lacosderepeticao.whiles;

import java.util.Scanner;

public class Aula02ExercicioImpares {
    static void main() {
        Scanner inputData = new Scanner(System.in);
        System.out.println("Digite um número desejado: ");
        int numeroUsuario = inputData.nextInt();
        int i = 0;
        while (i <= numeroUsuario) {
            if (i % 2 != 0) {
                System.out.println("i = " + i);

            }
            i = i + 1;
        }

    }
}
/* Eu como usuario gostaria de imprimir
todos os numeros impares de 0 ate o valor
digitado pelo usuario
meu codigo ficou da seguinte maneira(codigo do wiilian no principal)
onde ele usa resto para reconhecer se é impar :
Scanner inputData = new Scanner(System.in);
        System.out.println("Digite um número desejado: ");
        int numeroUsuario = inputData.nextInt();
        int inicial = 1;
        while (inicial != numeroUsuario && inicial <= numeroUsuario){
            System.out.println(inicial);
            inicial = inicial + 2;
        }
 */