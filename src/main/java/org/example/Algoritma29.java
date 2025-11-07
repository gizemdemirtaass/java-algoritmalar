package org.example;

import java.util.Scanner;

//Basamak Toplamı
public class Algoritma29 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Sayı gir: ");
            int n = sc.nextInt();
            int toplam = 0;

            while (n > 0) {
                toplam += n % 10;
                n /= 10;
            }

            System.out.println("Basamak toplamı: " + toplam);
        }
    }


