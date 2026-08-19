package academy.devdojo.variaveis;

public class PorcentagemSalario {
    public static void main(String[] args) {
        float salario = 1000.00F; //no Java, todo decimal é considerado um float, a nao ser q usamos f
        double porcentagem = 0.3;
        double porcentagemSalario = salario * porcentagem;
        System.out.println(porcentagemSalario);

}}
