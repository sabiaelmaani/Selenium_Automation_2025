package Day2_100725;

import java.util.ArrayList;

public class T4_ArrayList_Integer {
    public static void main(String[] args) {

        //declare the integer areacode array list
        ArrayList<Integer> areaCode = new ArrayList<>();
        areaCode.add(212);
        areaCode.add(718);
        areaCode.add(917);
        areaCode.add(505);

        System.out.println("First value is " + areaCode.get(0) + " and the last value is " + areaCode.get(3));

    }//end of main
}//end of class
