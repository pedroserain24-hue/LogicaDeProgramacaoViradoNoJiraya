package academy.devdojo.estruturascondicionais.ifelse;

public class ImparOuPar {
    static void main() {
        // + - / * %
        int numero = 199;
        if (numero % 2 == 0) {
            System.out.println("O valor é par");
        } else {
            System.out.println("O valor é impar");
        }
    }
}

/* Dado um determinado número inteiro
imprima se ele é impar ou par
Resto da divisao por 2 se for par var ser 0
senão vai ser ímpar
minha solucao aqui e a solucao da video aula rodando
        int numero = 199;
        int resto = numero % 2;
        if (resto == 0) {
            System.out.println("O valor é par");
        } else {
            System.out.println("O valor é impar");
        }
 */