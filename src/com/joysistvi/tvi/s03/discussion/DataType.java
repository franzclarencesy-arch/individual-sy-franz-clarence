package com.joysistvi.tvi.s03.discussion;

public class DataType {
    public static void main(String[] args) {

            boolean isActive = true;
            char  middleInnitial = 'E';
            byte num = 100;
            short num2 = 200;
            int num3 = 10_000_000;
            long num4 = 10_000_0000000L;
            float price = 10.56789F;
            double price2 = 69.4958764957694;
            String firstName ="Franz Clarence ";
            String lastName = "Sy,";



        System.out.println(isActive);

        // Expected Output: Sy, Franz E. \
        System.out.println(lastName + "," +  firstName + " " + middleInnitial + ',');
        //concatentation-> is the process of joining two or more strings together

    }
}
