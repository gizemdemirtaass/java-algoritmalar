package org.example;

import java.util.Scanner;

//Fibonacci Serisi
//
//0, 1, 1, 2, 3, 5, 8, 13, …
public class Algoritma30 {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Kaç terim? ");
            int n = sc.nextInt();

            int a = 0, b = 1, c;
            System.out.print(a + " " + b + " ");
            for (int i = 2; i < n; i++) {
                c = a + b;
                System.out.print(c + " ");
                a = b;
                b = c;
            }
        }
    }


