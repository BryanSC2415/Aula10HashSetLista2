package lista2Hashset;

import java.util.HashSet;
import java.util.Scanner;

public class convidadosHashset {
  public static void main(String[] args) {
    HashSet<String> convidados = new HashSet<>();
    Scanner sc = new Scanner(System.in);
    while (true){
    System.out.println("=========== Menu ===========");
    System.out.println("1 - Adicionar convidado");
    System.out.println("2 - Remover convidado");
    System.out.println("3 - Ver lista de convidados");
    System.out.println("4 - Sair");
    int escolha = sc.nextInt();
    sc.nextLine();
    switch (escolha){
        case 1:
            System.out.println("Digite o nome do convidado: ");
            String convidado = sc.nextLine().toLowerCase();
            convidados.add(convidado);
            break;
        case 2:
            System.out.println("Qual convidados deseja remover?");
            String remove = sc.nextLine().toLowerCase();
            convidados.remove(remove);
            break;
        case 3: 
            System.out.println("Aqui está a lista de convidados: ");
            System.out.println(convidados);
            break;
        case 4: 
            return;
    }
    }
}
  
}
