package academy.devdojo.estruturascondicionais.switchcase;

public class Aula01DiasDaSemana {
    static void main() {
        int dia = 10;
        switch (dia) {
            case 1:
                System.out.println("segunda");
                break;
            case 2:
                System.out.println("terça");
                break;
            case 3:
                System.out.println("quarta");
                break;
            case 4:
                System.out.println("quinta");
                break;
            case 5:
                System.out.println("sexta");
                break;
            case 6:
                System.out.println("sabadão");
                break;
            case 7:
                System.out.println("domingão");
                break;
            default:
                System.out.println("Dia inválido");
        }
        System.out.println("Fim do programa");
    }
}
/* primeira regrinha, colocamos case e depois o tipo da
variavel q estamos analisando
se colocarmos int dia = 1 e rodar ele printa ambos
isso por causa da forma que o switch funciona, sempre que encontra um valor dentro do case
que da um match com o valor que voce definiu, ele vai começar a executar o codigo e
depois vai executar todos os códigos abaixo, ignorando os respectivos cases, ent breakamos
(so cabe em um switch ou loop, n if-else etc) - logicas complexa n é bom usar break
o default smp vai ser executado smp q o match dos cases for false
 */