package org.foundation.Task6;

public class Task6 {
    static double afterTax(double prize,double Tax){
        return prize+(prize*Tax);
    }
    public static void main(String[] args) {
        double final1=afterTax(6000,0.18);
        double final2=afterTax(80000,0.18);

        System.out.println("product 1 : "+final1);
        System.out.println("Product 2 : "+final2);
    }
}
