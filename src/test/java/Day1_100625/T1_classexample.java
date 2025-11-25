package Day1_100625;

public class T1_classexample {

    public static void main(String[] args) {
        //store a message into a string variable
        String message = "Welcome back Arisha";

        //define the split command
        // split it by spaces
        String[] splitMessage = message.split(" ");

        //print out the third word only to isolate the name
        System.out.println("My name is: " + splitMessage[2]);

    }//end of main

}//end of class
