package org.example;

import java.util.Scanner;

//Girilen Sayının Binary (İkilik) Karşılığını Yazdır


public class Algoritma18 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Sayı gir: ");
            int n = sc.nextInt();

            String binary = "";

            while (n > 0) {
                binary = (n % 2) + binary;
                n /= 2;
            }
            //System.out.println(Integer.toBinaryString(n));

            System.out.println("Binary karşılığı: " + binary);

            //System.out.println("Binary karşılığı : "+Integer.toBinaryString(n));

        }
    }


