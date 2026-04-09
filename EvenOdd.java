import java.util.Scanner;
// why file name is same as class name
public class EvenOdd {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // The if-else logic
        // == mean comparision in between the two
        if (num % 2 == 0) {
            // if the number is devided  by 2 then the no. is even 
            System.out.println(num + " is even.");
        } 
        else 
            {// if the no is not devided by 2 then the no is odd
            System.out.println(num + " is odd.");
        }
        
        sc.close();
    }
}