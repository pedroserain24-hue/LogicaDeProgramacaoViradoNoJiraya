package academy.devdojo.arrays.multidimensionais;

public class Aula01IntroducaoArraysMultidimensionais {
    static void main() {
        int[][] arrayMulti1 = new int[2][2];
        arrayMulti1[0][0] = 22;
        arrayMulti1[0][1] = 11;
        arrayMulti1[1][0] = 44;
        arrayMulti1[0][1] = 55;
        System.out.println(arrayMulti1[0][1]);
    }
}
/* pra imprimir tem q pegar a posição i e j */