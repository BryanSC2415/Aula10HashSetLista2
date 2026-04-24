package lista2Hashset;

import java.util.HashSet;
import java.util.Scanner;

public class dicionarioHashset {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    HashSet<String> sla = new HashSet<>();
    String rep;
    do {
        System.out.println("Digite uma palavra (digite 'FIM' para encerrar o programa): ");
        rep = sc.nextLine();
        if (!rep.equals("FIM")){
            sla.add(rep);
        }
        
    } while (!rep.equals ("FIM"));
    System.out.println(sla);
    System.out.println(sla.size());
    
}
}
