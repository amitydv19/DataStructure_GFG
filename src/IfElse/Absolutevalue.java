//Take integer input and print the absolute value of that integer.

package IfElse;

import java.util.Scanner;

public class Absolutevalue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number");
        int n = sc.nextInt();
        if (n < 0) n = -n;
            System.out.println(n);
//        else {
//            System.out.println(-n);
//        }
    }
}
