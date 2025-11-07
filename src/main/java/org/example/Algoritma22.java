package org.example;

import java.util.Random;

//Rastgele Üretilen 100 Sayının Standart Sapmasını Hesapla
public class Algoritma22 {


        public static void main(String[] args) {
            Random rand = new Random();
            int[] sayilar = new int[100];
            double toplam = 0;

            for (int i = 0; i < 100; i++) {
                sayilar[i] = rand.nextInt(1000);
                toplam += sayilar[i];
            }

            double ort = toplam / 100;
            double kareToplam = 0;

            //for (int s : sayilar) {
            //    kareToplam += Math.pow(s - ort, 2);
            //}
            for (int i = 0; i < sayilar.length; i++) {
                kareToplam += Math.pow(sayilar[i] - ort, 2);
            }


            double sapma = Math.sqrt(kareToplam / 100);
            System.out.println("Ortalama: " + ort);
            System.out.println("Standart sapma: " + sapma);
        }
    }


    //import java.util.*;
//
////Rastgele Üretilen Sayının Standart Sapmasını Hesapla (Sayının miktarı bilinmiyor)
//public class Ornek {
//  public static void main(String[] args){
//      Random random = new Random();
//      Scanner scanner = new Scanner(System.in);
//      System.out.print("Dizi kaç terimli olsun : ");
//      int n = scanner.nextInt();
//      int[] dizi = new int[n];
//
//      double kareToplam = 0;
//      double toplam =0;
//
//
//      for (int i=0; i<dizi.length; i++){
//          dizi[i] = random.nextInt(1000);
//          System.out.println("Sayı " + (i+1) + " : "+ dizi[i]);
//          toplam += dizi[i];
//      }
//      double ortalama = toplam/dizi.length;
//
//      for (int i=0; i<dizi.length; i++){
//          kareToplam += Math.pow((dizi[i]-ortalama),2);
//      }
//
//      double sapma = Math.sqrt(kareToplam/dizi.length);
//
//      System.out.println("Dizinin elemanlarının ortalaması : "+ortalama);
//      System.out.println("Dizinin stardart sapması : "+sapma);
//  }
//
//
//}


