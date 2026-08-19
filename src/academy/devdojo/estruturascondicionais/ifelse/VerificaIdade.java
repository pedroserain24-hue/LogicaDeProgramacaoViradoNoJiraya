package academy.devdojo.estruturascondicionais.ifelse;

public class VerificaIdade {
    static void main() {
        int idade = 100;
        // ==, !=, >, >=, <, <=
        if (idade > 18) {
            System.out.println("adulto");
        } else
            System.out.printf("Nao eh adulto");

    }
}
/*
Receba uma idade como entrada
Se a idade for maior que 18 imprima "adulto"
senão imprima " não é adulto"
*/