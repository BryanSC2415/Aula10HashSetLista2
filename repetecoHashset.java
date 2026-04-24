package lista2Hashset;

import java.util.HashSet;
import java.util.Scanner;

public class repetecoHashset {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    HashSet<Integer> nums = new HashSet<>();
    
    while (true) {
        System.out.println("Digite um número: ");
        int num = sc.nextInt();
        if (!nums.add(num)){
            System.out.println("Programa encerrado.");
            break;
        }
        
    
}
}
}
