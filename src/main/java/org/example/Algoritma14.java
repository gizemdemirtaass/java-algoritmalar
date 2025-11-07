package org.example;

import java.util.Scanner;

//Girilen Sayının Kaç Basamaklı Olduğunu Bulma
//Bir sayının basamak sayısını bulmak için:
//Sayıyı 10’a bölmeye devam ederiz (/ 10),
//Her bölümde bir basamak silinir.
//Sıfır olana kadar kaç kez böldüysek, o kadar basamak vardır.
public class Algoritma14 {
    public static void main(String[] args){
        System.out.print("Bir sayı giriniz : ");
        Scanner scanner = new Scanner(System.in);
        int sayi = scanner.nextInt();

        int sayac = 0;

        int temp = Math.abs(sayi); //Negatif ise pozitif yap!

        if (temp==0){
            sayac=1; //0 sayısı 1 basamaklıdır
        }
        else {
            while (temp>0){
                temp/=10;
                sayac++;
            }
        }
        System.out.println(sayi + " sayısı "+ sayac + " kadar basamaklıdır.");
    }
}
