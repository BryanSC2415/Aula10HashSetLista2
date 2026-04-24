package lista2Hashset;

import java.util.HashSet;
import java.util.Scanner;

public class loginHashset {
   public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       HashSet<String> nomes = new HashSet<>();
       nomes.add("bryan");
       nomes.add("pablo");
       nomes.add("bernardo");
       nomes.add("pietro");
       nomes.add("daniel");
       System.out.println("Digite seu nome para fazer login: ");
       String nome = sc.nextLine().toLowerCase();
       if (nomes.contains(nome)){
           System.out.println("Sinto muito, mas já temos um usuário com este nome.");
       } else {
           System.out.println("Cadastro adicionado!");
       }
   }
 
}
