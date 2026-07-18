package Recursion;

import java.util.Scanner;

public class Multiplication_NoStar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any 2 number");

        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        System.out.println("The Product of m and n without * is:");
        System.out.println(product(num1,num2));
    }
    static int product(int m,int n){
        if(m==0 || n==0)
              return 0;

        return m+product(m,n-1);
    }
}
