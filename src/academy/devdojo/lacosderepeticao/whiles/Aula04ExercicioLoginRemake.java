package academy.devdojo.lacosderepeticao.whiles;

import java.util.Scanner;

public class Aula04ExercicioLoginRemake {
    static void main() {
        final String login = "Devdojo";
        final String senha = "viradonojiraya";
        Scanner teclado = new Scanner(System.in);
        while (true) {
            System.out.println("Login: ");
            String logininicial = teclado.next();
            System.out.println("Senha: ");
            String senhainicial = teclado.next();
            if (logininicial.equalsIgnoreCase(login) && senhainicial.equalsIgnoreCase(senha)) {
                System.out.println("ACESSO CONCEDIDO");
                break;


            }
            System.out.println("ACESSO NEGADO");
        }

    }
}


/*nessa classe eu vou fazer o mesmo exercicio mas
usando uma lógica diferente daquela que eu utilizei em
Aula04ExercicioLogin. Dessa vez fazendo como o William fez
*lembrar de conceito de final string

Apresentar ao usuário uma tela solicitando um login e depois uma senha,
o usuário e senha corretos devem estar armazenados em constantes no seu programa.
Se o usuário acertar o usuário e a senha exibir a mensagem ACESSO CONCEDIDO,
caso contrário exibir a mensagem ACESSO NEGADO e voltar a pedir o usuário e senha,
essa condição deve-se repetir até que o usuário acerte a combinação.
 */