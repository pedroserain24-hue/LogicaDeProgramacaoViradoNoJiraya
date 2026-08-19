package academy.devdojo.arrays.unidimensional;

import java.util.Scanner;

public class Aula03ExercicioArrays {
    static void main() {
        int[] v1 = new int[9];
        int[] v2 = new int[9];
        int[] result = new int[9];
        Scanner input = new Scanner(System.in);
        System.out.println("Digite os valores de V1");
        for (int i = 0; i < v1.length; i++) {
            v1[i] = input.nextInt();
        }
        System.out.println("Digite os valores de J1");
        for (int i = 0; i < v2.length; i++) {
            v2[i] = input.nextInt();
        }
        System.out.println("O resultado das x's é: ");
        for (int i = 0; i < result.length; i++){
            result[i] = v1[i] * v2[i];
            System.out.print(result[i]+ " ");
        }

    }
}
/*armazenar em dois vetores V1 e V2 9 valores
numericos inteiros e exibir o resultado da multiplicação
dos numeros do V1 com os correspondentes em V2
ex; V1 = 1,2,3,4
V2 = 1,2,3,4
V3 = 1, 4, 6, 8[
println é p printar de lnha em linha sem o ln printa na m
mesma linha
 */