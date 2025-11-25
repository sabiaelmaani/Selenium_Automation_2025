package Day5_102025;

public class T4_Loop_Array_Conditions {
    public static void main(String[] args) {
        //create a linear array of fruits
        String[] fruits = new String[]{"Apple","Banana","Orange","Mango","Grapes","Pineapple"};

        //loop through entire array but print only when the fruit is grape or pineapple
        for(int i=0; i<fruits.length; i++) {
            if(fruits[i].equals("Grapes")){
                System.out.println("Fruit is " + fruits[i]);
            }
            else if(fruits[i].equals("Pineapple")){
                System.out.println("Fruit is " + fruits[i]);
            }
        }//end of loop
    }//end of main
}//end of class
