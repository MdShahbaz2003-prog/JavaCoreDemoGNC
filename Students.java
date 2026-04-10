public class Students {
    // Step 1: Declare student attributes
    String name;
    int rollNo;
    int marks;

    // Step 2: Creating a method to display student details
    // This must be inside the class braces
    void display() {
        System.out.println("Roll no : " + rollNo);
        System.out.println("Name    : " + name);
        System.out.println("Marks   : " + marks);
        System.out.println("        ");
    }

    public static void main(String[] args) {
        // Step 3: Create an object of the class
        Students s1 = new Students();

        // Assigning values to the object's attributes
        s1.name = "John Doe";
        s1.rollNo = 101;
        s1.marks = 85;

        // Step 4: Call the method using the object
        s1.display();
        
        // You can create another student object too!
        Students s2 = new Students();
        s2.name = "Jane Smith";
        s2.rollNo = 102;
        s2.marks = 92;
        s2.display();
    }


}



