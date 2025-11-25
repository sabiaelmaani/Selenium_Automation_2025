package Day2_100725;

import java.util.ArrayList;

public class T3_ArrayList_String {

    public static void main(String[] args) {
        //create countries array list
        ArrayList<String> countries = new ArrayList<>();
        countries.add("Australia");
        countries.add("Canada");
        countries.add("China");
        countries.add("India");
        countries.add("Japan");

        //print out the first and the third value from the countries list

        System.out.println("first value is " + countries.get(0) + " and the third value is " + countries.get(2));

        countries.add("Norway");
        System.out.println("second value is " + countries.get(0));
    }//end of main
}//end of class

