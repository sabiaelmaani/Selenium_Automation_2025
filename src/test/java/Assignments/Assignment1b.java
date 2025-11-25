package Assignments;

import java.util.ArrayList;

public class Assignment1b {

    //create string and integer array list
    //call them region and areaCode and create 3 values each

    public static void main(String[] args) {
        ArrayList<String> region = new ArrayList<>();
            region.add("Europe");
            region.add("Asia");
            region.add("UAE");

        ArrayList<Integer> areaCode = new ArrayList<>();
            areaCode.add(304);
            areaCode.add(949);
            areaCode.add(240);

        //print out only the first and last value from region list
        System.out.println(region.get(0) + " " + region.get(2));

        //print out only the second and third value from the areaCode list
        System.out.println(areaCode.get(1) + " " + areaCode.get(2));

        //print out the size of the region list
        System.out.println(region.size());

    }//end of main

}//end of class
