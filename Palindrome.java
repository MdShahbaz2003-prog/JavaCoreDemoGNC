


public class Palindrome {
    public static void main(String[] args) {
        // Step 1: Declare variables

        String original = "level"; 
        String reverse = ""; 

        // Step 2: Create a for loop for looping backward
        // Start at index 4 (l.length - 1) and go down to 0


        for (int i = original.length() - 1; i >= 0; i--) {
            reverse = reverse + original.charAt(i);
        }
            // ignoreCase 
        // Step 3: Comparison logic
        if (original.equalsIgnoreCase(reverse)) {
            System.out.println(original + " is a palindrome.");
        } else {
            System.out.println(original + " is not a palindrome.");
        }
    }
}

// step 1  declare a variable  original and reverse 
// step 2 Create a for loop for looping vackward 
//eg for( int i = original.length() -1;i>=0;i--)
//reverse =reverse+ original.charAt(I);}

// if ( original.equalsIgnaorCase(reverse))
// " it is palindrome
// else " it is not a palindrome " 