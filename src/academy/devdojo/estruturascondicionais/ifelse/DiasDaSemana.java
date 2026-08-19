package academy.devdojo.estruturascondicionais.ifelse;

//receba um numero inteiro do usuario e imprima o dia da semana correspondente
// sendo 1 segunda feira
public class DiasDaSemana {
    static void main() {
        int numero = 10;
        if (numero == 1) {
            System.out.println("Segunda feira");
        }else if (numero == 2 ){
            System.out.println("Terca feira");
        }else if (numero == 3 ){
            System.out.println("Quarta feira");
        }else if (numero == 4 ){
            System.out.println("Quinta feira");
        }else if (numero == 5 ){
            System.out.println("sexta feira");
        }else if (numero == 6 ){
            System.out.println("Sabado");
        }else if (numero == 7 ){
            System.out.println("Domingo");
        }
    }
}
/* a partir daqui vamos aprender sobre o switch case
Transformando o código muito mais compacto e organizado
pois quanto mais organizado, melhor
 */