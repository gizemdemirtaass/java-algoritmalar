package org.example;

import java.util.Scanner;


//Faktöriyel Hesaplama
public class Algoritma27 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Sayı gir: ");
            int n = sc.nextInt();

            long fak = 1;
            for (int i = 1; i <= n; i++) {
                fak *= i;
            }
            System.out.println(n + "! = " + fak);
        }
    }


