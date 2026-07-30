

import java.util.Scanner;
 
 public class area{
 
    public static void main(String[] args){
        double pi = 3.12;
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();

        int radius = r*r;
        int area = (int) pi*radius;

        System.out.println("the area is " + area);


    }
 }