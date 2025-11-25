package Day3_101325;

public class T2_While_Loop {
    public static void main(String[] args) {
        //create a linear array of countries
        String[] countries = new String[]{"USA","Canada","Mexico","Bangladesh","China","India"};

        //loop through entire array and print out each of the values using while
        int i = 0;//your starting point comes first
        while(i<countries.length) {
            System.out.println("Country is " + countries[i]);
            i++;//which is same as i = i+1
        }//end of loop
    }//end of main
}//end of class
