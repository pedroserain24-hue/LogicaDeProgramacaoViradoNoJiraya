package academy.devdojo.arrays.unidimensional;

public class Aula01IntroducaoArrays {
    static void main() {
        double[] notas = new double[4];//dentro das chaves vai o tamanho
        notas[0] = 7.5;
        notas[1] = 8.0;
        notas[2] = 3;
        notas[3] = 6;
        System.out.println("Tamanho do array: "+notas.length);
        for (int i = 0; i < notas.length; i++) {
            System.out.println(notas[i]);
        }
    }
}
