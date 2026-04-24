package lista2Hashset;

import java.util.HashSet;
import java.util.Scanner;

public class filtroHashset {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    HashSet<Integer> sla = new HashSet<>();
    int[] array = new int[10];
    for (int i = 0; i < 10; i++) {
    System.out.println("Digite um número: ");
    array[i] = sc.nextInt();
    }
    for (int num : array){
        if (num % 2 == 0){
            sla.add(num);
        }
    }
System.out.println(sla);    
}
}
