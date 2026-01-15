package Sortingss;

public class Swapping {
    public static void main(String args[]){
        //2 types of swapping other are also but these are general
        //type 1 ;using only 2 vairable
        int a =2;
        int b=1;

        System.out.println("before swapping : a = " + a + " b = " + b);
        //swapping
        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println("\nafter swapping : a = " + a + " b = " + b);

        //2nd way
        //using 3rd variable
        int i=2;
        int j=4;

        System.out.println("\nbefore swapping : i = " + i + " j = " + j);
        int temp =i;
        i =j;
        j = temp;

        System.out.println("\nAfter swapping : i = " + i + " j = " + j);
    }
}
