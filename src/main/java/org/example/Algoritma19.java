package org.example;

import java.util.Arrays;
import java.util.Scanner;

//Girilen Kelimenin Harflerini Alfabetik Sıraya Diz
public class Algoritma19 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Kelime gir: ");
            String kelime = sc.nextLine();

            char[] harfler = kelime.toCharArray(); //Harf dizisine çevrilir
            Arrays.sort(harfler);

            System.out.println("Alfabetik sıralama: " + new String(harfler));
            //**********************
            for (int i = 0; i < harfler.length; i++) {
                System.out.print(harfler[i]);
                if (i < harfler.length - 1) {
                    System.out.print(", ");
                }
            }
            //************************
            for (int i = 0; i < harfler.length; i++) {
                System.out.println(harfler[i] + " ");

            }
        }
    }

    //for (int i = 0; i < harfler.length; i++) {
//    System.out.print(harfler[i]);
//    if (i < harfler.length - 1) {
//        System.out.print(", ");
//    }
//}

