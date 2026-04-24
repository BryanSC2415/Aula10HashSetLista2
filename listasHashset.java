package lista2Hashset;

import java.util.HashSet;
import java.util.Scanner;

public class listasHashset {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    HashSet<String> listaA = new HashSet<>();
    HashSet<String> listaB = new HashSet<>();
    System.out.println("Digite 5 nomes para preencher a lista A: ");
    for (int i = 0; i < 5; i++) {
        listaA.add(sc.nextLine().toLowerCase());
    }
    System.out.println("Digite 5 nomes para preencher a lista B: ");
    for (int i = 0; i < 5; i++) {
        listaB.add(sc.nextLine().toLowerCase());
    }
    HashSet<String> iguais = new HashSet<>(listaA);
    iguais.retainAll(listaB);
    System.out.println("Resultados: ");
    System.out.println("Lista A: "+listaA);
    System.out.println("Lista B: "+listaB);
    System.out.println("Nomes em ambas as listas: "+iguais);
    System.out.println("Valeu!");
}
}
