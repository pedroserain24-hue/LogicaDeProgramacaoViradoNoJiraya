package academy.devdojo.arrays.unidimensional;

import java.util.Scanner;

public class Aula03ExercicioArraysMelhorado {
    static void main() {
        int[] array1 = new int[3];
        int[] array2 = new int[3];
        int[] array3 = new int[3];
        Scanner input = new Scanner(System.in);
        String resultadoMultiplicacaoArrays = "";
        for (int i = 0; i < array1.length; i++) {
            System.out.println("Vetor 1, posição " + i + ": ");
            array1[i] = input.nextInt();
            System.out.println("Vetor 2, posição " + i + ": ");
            array2[i] = input.nextInt();
            array3[i] = array1[i] * array2[i];
            resultadoMultiplicacaoArrays = resultadoMultiplicacaoArrays + array3[i]+ " ";
        }
        System.out.println(resultadoMultiplicacaoArrays);
    }
}
/* como de costume aqui é a solução do william 
O mestre do DevDojo
podemos criar o Array dessa maneira, o que simplifica
um pouco para nós
 int[] array1 = {1,2,3,4,5};
        for (int i = 0; i < array1.length; i++) {
        }
    }
mas ele vai fazer normal, outro jeito q ficaria sem o input seria:
static void main() {
        int[] array1 = {1,2,3,4,5,6,7,8,9};
        int[] array2 = {2,3,4,5,6,7,8,9,0};
        System.out.println("O resultado da multiplicação é: ");
        for (int i = 0; i < array1.length; i++) {
            System.out.print(array1[i] * array2[i]+" ");
        }
    }
mas estamos fazendo c o input ent marcha e boa
 */