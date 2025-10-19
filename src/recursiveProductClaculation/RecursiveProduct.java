package recursiveProductClaculation;

import java.util.Scanner;

public class RecursiveProduct {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        
        System.out.println("Enter five numbers:");
        for (int i = 0; i < 5; i++) {
            numbers[i] = scanner.nextInt();
        }
        
        int product = calculateProduct(numbers, 0);
        System.out.println("The product of the five numbers is: " + product);
        
        scanner.close();
    }
    
    public static int calculateProduct(int[] numbers, int index) {
        if (index == numbers.length) {
            return 1; // Base case: product of no numbers is 1
        }
        return numbers[index] * calculateProduct(numbers, index + 1);
    }
}