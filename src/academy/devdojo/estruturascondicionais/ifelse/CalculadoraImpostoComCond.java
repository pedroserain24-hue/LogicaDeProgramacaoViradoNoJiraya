package academy.devdojo.estruturascondicionais.ifelse;

public class CalculadoraImpostoComCond {
    static void main() {
        float salario = 5000.30F;
        float resultado = 0.0F;
        String porcentagem = "";
        if (salario > 4500) {
            resultado = salario * 0.3F;
            porcentagem = "30%";
        } else {
            resultado = salario * 0.1F;
            porcentagem = "10%";
        }
        System.out.println("A porcentagem final é de "+porcentagem+ " = " + resultado);
    }

}
/* dado um determinado salário
se o salario for maior que 4500 imprima 30% do valor
senao, imprima 15% do valor
após finalizar: tivemos desafios e as resoluções finais da video aula
estao aqui acima
desafio: Utiliza apenas uma variavel para guardar o resultado e imprimir no final
(lembrar do conceito de escopos)
desafio 2: Diga na impressao se eh 30 ou 10%
meu código abaixo, o da aula acima, sendo que a parte do segundo desafio
segue abaixo do primeiro codigo, sendo que ele fez diferente, criando uma string
nao um if-else
{
        double salario = 4000;
        if (salario > 4500) {
            salario = salario * 0.3;
        } else
            salario = salario * 0.15;
        System.out.println(salario);
    }
}
 */