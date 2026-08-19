package academy.devdojo.lacosderepeticao.fors;

import java.util.Scanner;

public class Aula03ExercicioForAninhadoRemake {
    static void main() {
        for (int i = 1; i <= 10 ; i++) {
            System.out.println("Fazendo tabuada do numero: "+i);
            for (int j = 1; j <= 10; j++) {
                System.out.println(i  + "x" + j + " = "+ (i*j));
            }
        }
    }
}
/* nao entendi mt bem o exercicio entao vou refazer
aqui da maneira que o William fez, mas precisamos de
2 laços de repetição aninhados (nested)
um pra um lado da multiplicação, o outro pro outro lado
 */