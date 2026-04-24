package lista2Hashset;

import java.util.HashSet;
import java.util.Scanner;

public class duplicadosHashset {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Digite o tamanho do array: ");
        int tamanho = sc.nextInt();
        int[] array = new int[tamanho];
        HashSet<Integer> nums = new HashSet<>();
    System.out.println("Digite os números");
    for (int i = 0; i < tamanho; i++) {
        array[i] = sc.nextInt();
        nums.add(array[i]);
        
}
    System.out.println(nums);
    
    
}
 
}
