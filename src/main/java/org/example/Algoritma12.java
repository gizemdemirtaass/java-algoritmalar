package org.example;

//Given an integer, multiply it with 3, add 5 and substract 2.
//if the result  is an odd number, return 'Odd' otherwise return 'Even
//ex:
//İnput: 5
//output "even"
//input: 8
//Output: "Odd"

import java.util.Scanner;

public class Algoritma12 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Bir integer tam sayı giriniz : ");
        int sayi = scanner.nextInt();

        int sonuc = (sayi*3)+5-2;

        if ((sonuc%2)==0){
            System.out.println("Output : 'Even'");
        }
        else {
            System.out.println("Output : 'Odd'");
        }

    }
}
