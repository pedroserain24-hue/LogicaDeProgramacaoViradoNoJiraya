package academy.devdojo.estruturascondicionais.ifelse;

import java.util.Scanner;

public class CadastroDeLogin {
    static void main() {
        Scanner inputName = new Scanner(System.in);
        System.out.println("Digite o seu nome para novo cadastro: ");
        String userName = inputName.next();
        if (userName.equals("") || userName.equalsIgnoreCase("admin") || userName.equalsIgnoreCase("administrador")){
            System.out.println("usuario invalido");
        } else {
            System.out.println(userName+ " cadastrado(a) com sucesso");
        }
    }
}
/* Eu, como administrador do sistema, gostaria de permitir que os próprios
usuários cadastrassem o nome de usuario (login) no sistema para agilizar
o processo de migração do sistema antigo para o novo

O usuario nao pode deixar o login vazio "", ou criar um usuario com o login
"admin" ou "administrador".
se o valor entrado for válido, o sistema deverá exibir uma mensagem
"<nome do usuario> cadastrado com sucesso", senão o sistema deverá
mostrar o erro "usuário inválido"
 */