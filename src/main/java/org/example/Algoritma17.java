package org.example;

import java.util.Arrays;
import java.util.Scanner;

//Girilen Sayının Basamaklarını Büyükten Küçüğe Sırala

public class Algoritma17 {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Sayı gir: ");
            int n = sc.nextInt();

            String s = String.valueOf(n);
            char[] basamaklar = s.toCharArray();

            Arrays.sort(basamaklar); // küçükten büyüğe
            System.out.print("Büyükten küçüğe: ");
            for (int i = basamaklar.length - 1; i >= 0; i--) {
                System.out.print(basamaklar[i]);
            }
        }
    }

//import java.util.*;
//
//public class Ornek {
//  public static void main(String[] args){
//      Scanner scanner = new Scanner(System.in);
//      System.out.print("Sayı giriniz : ");
//      int sayi = scanner.nextInt();
//      String n = String.valueOf(sayi);
//      char[] basamaklar = n.toCharArray();
//      Arrays.sort(basamaklar);
//      System.out.println("Küçükten büyüğe doğru sıralanışı : ");
//      for (int i=0; i< basamaklar.length; i++){
//          System.out.print(basamaklar[i] + " ");
//      }
//      System.out.println("Büyükten küçüğe doğru sıralanışı : ");
//      for (int i=basamaklar.length-1; i>=0; i--){
//          System.out.print(basamaklar[i] + " ");
//      }
//  }
//
//
//}
