package academy.devdojo.arrays.unidimensional;

import java.util.Scanner;

public class Aula02ArraysComForDesafio {
    static void main() {
        double[] notas = new double[4];
        Scanner scanner = new Scanner(System.in);
        double media = 0;
        double soma = 0;
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite a nota " + (i + 1));
            notas[i] = scanner.nextDouble();
            System.out.println("Nota " + (i + 1) + ":" + notas[i]);
            soma += notas[i];
        }
        System.out.println("-------------------------------");
        media = soma/ notas.length;
        System.out.println("Media das notas: "+media);
    }
}
/*desafio é fazer o mesmo output do codigo
da Aula02ArraysComFor
 */