package org.example;

import java.util.Scanner;

//Girilen cümledeki sesli harf sayısını bulma
public class Algoritma11_3 {


        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Bir cümle girin: ");
            String cumle = input.nextLine().toLowerCase();

            int sayac = 0;
            int length = cumle.length();
            for (int i = 0; i < length; i++) {
                char c = cumle.charAt(i);
                if ("aeiouöüı".indexOf(c) != -1) {
                    sayac++;
                }
            }

            System.out.println("Sesli harf sayısı: " + sayac);
        }
    }


