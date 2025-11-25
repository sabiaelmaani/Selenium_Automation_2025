package Day2_100725;


public class T2_LinearArray {
    public static void main(String[] args) {

        //Declare String linear array of countries
        String[] countries = new String[]{"USA", "Canada", "China"};

        //Declare integer linear array of random numbers
        int[] numbers = new int[]{22, 33, 50};

        //print out canada and china from countries array
        //Array starts always from 0
        System.out.println("The country is " + countries[1] + " and the last country is " + countries[2]);

        //print out the first and last integer from the numbers array
        System.out.println("The first number is " + numbers[0] + " and the last number is " + numbers[2]);

    }//end of main
}//end of class
