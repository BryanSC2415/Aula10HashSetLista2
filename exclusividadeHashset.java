package lista2Hashset;

import java.util.HashSet;
import java.util.Scanner;

public class exclusividadeHashset {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    HashSet<String> lista1 = new HashSet<>();
    HashSet<String> lista2 = new HashSet<>();
    System.out.println("Hobbys do primeiro amigo: ");
    for (int i = 0; i < 5; i++) {
    lista1.add(sc.nextLine().toLowerCase());
    }
    System.out.println("Hobbies do segundo amigo: ");
    for (int i = 0; i < 5; i++) {
    lista2.add(sc.nextLine().toLowerCase());
    }
    HashSet<String> unicos = new HashSet<>(lista1);
    unicos.removeAll(lista2);
    if (unicos.isEmpty()){
        System.out.println("Não há nenhum hobby diferente nas listas.");
    } else {
        for (String a : unicos) {
            System.out.println(a);
        }
        System.out.println("Total de hobbies: "+unicos.size());
    }
}
 
}
