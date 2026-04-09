public class fibonaci {
    public static void main(String[] args) {

        int count = 10; 
        int num1 = 0; 
        int num2 = 1;
        int i = 1; // Initialize the counter

        System.out.println("Fibonacci Series of " + count + " numbers:");

        while (i <= count) {
            System.out.print(num1 + " ");

            // Logic to calculate the next term
            int sumOfPrevtwo = num1 + num2;
            num1 = num2;
            num2 = sumOfPrevtwo;

            i++; // Increment the counter
        }
    }
}
/*...uploading code on Github
step 1 create a repository eg of java core. . */ 
