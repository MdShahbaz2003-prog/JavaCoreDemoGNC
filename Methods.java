
    // write a program to build methods for add substract multiply devide and so on
    // step 1 Declare two numbers ( may be taken from user also)
    // step 3 four  methods methods 1 = a+b methods 2=a_b methods 3=a*b methods4 =a/b
public class Methods {

    // method 1 addition
    public static int add(int a,int b) {
        return  a+b;
    }
    // methods 2
            public static int substract(int a,int b) {
                return a-b;
            }
        // methods 3
                        public static int Multiply(int a,int b) {
                            return a*b;
                        }
///methods4
                                       
/*
 public static int Devide(int a,int b)
 if (b==o)
 return string="Not Defined" */ 

public static int Devide(int a,int b) {
    return a/b;
      }
                                    

    
    public static void main(String[]args){

        /* Scanner sc=new Scanner(System.in);
         */
        int num1 = 20;
        int  num2 = 30;

        System.out.println("Addition :" + add(num1, num2) );
                System.out.println("Substraction :" + substract(num1,num2) );
                        System.out.println("Multiply :" + Multiply(num1, num2) );
                                System.out.println("Devidion  :" + Devide(num1 ,num2) );


    }




    
}
