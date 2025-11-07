package org.example;

import java.util.Scanner;

//Sayının Asal çarpanlarını bulma

//Verilen sayının asal çarpanlarını listele.
//
//🔍 Mantık:
//
//Bir sayının asal çarpanları, o sayıyı bölen asal sayılardır.
//Örneğin:
//60 = 2 × 2 × 3 × 5 → asal çarpanlar: 2, 3, 5
//
//🧠 Algoritma:
//
//Sayıyı 2’den başla test etmeye.
//
//Sayı, test ettiğin sayıya bölünüyorsa o sayıyı yazdır ve bölmeye devam et.
//
//Bölünmüyorsa sıradaki sayıya geç.
//
//Sayı 1 olana kadar devam et.
public class Algoritma31 {

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Bir sayı giriniz: ");
            int n = input.nextInt();

            System.out.print("Asal çarpanlar: ");
            for (int i = 2; i <= n; i++) {
                while (n % i == 0) {
                    System.out.print(i + " ");
                    n /= i;
                }
            }
        }
    }


