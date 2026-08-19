package academy.devdojo.lacosderepeticao.whiles;

import java.util.Scanner;

public class Aula04ExercicioLogin {
    static void main() {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Login: ");
        String login = teclado.next();
        System.out.println("Senha: ");
        String senha = teclado.next();
        String loginCorreto = "Devdojo";
        String senhaCorreta = "ViradoNoJiraya123";
        while (!login.equalsIgnoreCase(loginCorreto) || !senha.equalsIgnoreCase(senhaCorreta)) {
            System.out.println("ACESSO NEGADO");
            System.out.println("TENTE NOVAMENTE");
            login = teclado.next();
            senha = teclado.next();
        }
        System.out.println("ACESSO CONCEDIDO");

    }
}
/*
Apresentar ao usuário uma tela solicitando um login e depois uma senha,
o usuário e senha corretos devem estar armazenados em constantes no seu programa.
Se o usuário acertar o usuário e a senha exibir a mensagem ACESSO CONCEDIDO,
caso contrário exibir a mensagem ACESSO NEGADO e voltar a pedir o usuário e senha,
essa condição deve-se repetir até que o usuário acerte a combinação.
vou fazer a fim de treinar o código da maneira que o William fez em outra classe
 */