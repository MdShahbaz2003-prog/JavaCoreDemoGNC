
    // finding a fctorial of entered no
    // step 1 Declare a variable with hard code value with long type
    // step 2 create a loop  
    // for(int i=1 ; i<= number: i++)
    // factorial *=i ; // 
    

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long n = sc.nextInt();
        
        long result = 1;
        
        for (int i = 1; i <= n; i++) {
            result *= i; // result = result * i
        }
        
        System.out.println("Factorial of " + n + " is: " + result);
        sc.close();
    }
}
