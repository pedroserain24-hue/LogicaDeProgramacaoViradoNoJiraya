package academy.devdojo.arrays.multidimensionais;

import java.util.Scanner;

public class Aula02InicializandoArraysMultidimensionais {
    static void main() {
        int[][] arrayMulti1 = new int[2][3];
//        arrayMulti1[0][0] = 22;
//        arrayMulti1[0][1] = 11;
//        arrayMulti1[0][2] = 54;
//        arrayMulti1[1][0] = 44;
//        arrayMulti1[1][1] = 56;
//        arrayMulti1[1][2] = 76;
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < arrayMulti1.length; i++) {
            for (int j = 0; j < arrayMulti1[i].length; j++) {
                System.out.println("Digite o valor da posicao ["+i+"]["+j+"]");
                arrayMulti1[i][j] = scanner.nextInt();
            }
        }
        for (int i = 0; i < arrayMulti1.length; i++) { //aq tamo pegando o tamanho base do array
            for (int j = 0; j < arrayMulti1[i].length; j++) { //aq ja n pego mais a base pego o tamanho do array dentro do array
                System.out.println("["+i+"]["+j+"]="+arrayMulti1[i][j]);
            }
        }
    }
}
