package Day5_102025;

public class T3_Multiple_conditions {
    public static void main(String[] args) {


        //declare three integer variables
        int a = 30;
        int b = 20;
        int c = 10;

        //using multiple conditions verify when a+b is greater than c, less than c or equal to c
        if((a + b) > c) {
            System.out.println("a + b is greater than c");
        } else if((a + b) < c) {
            System.out.println("a + b is less than c");
        } else {
            System.out.println("a + b is equal to c");
        }//end of elseif

    }//end of main
}//end of class
