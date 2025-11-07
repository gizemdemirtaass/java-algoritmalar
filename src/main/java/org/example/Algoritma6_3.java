package org.example;

import java.util.Arrays;
import java.util.Scanner;
//Kullanıcıdan kaç sayı gireceğini öğren.
//Kullanıcının tek tek sayıları girmesini sağla.
//Bu sayıları bir diziye yerleştir.
//Diziyi ters çevir.
//Hem orijinal hem de ters çevrilmiş halini ekrana yazdır.

public class Algoritma6_3 {
    public static void main(String[] args){
        Scanner scanf = new Scanner(System.in);
        System.out.println("Kaç sayı girmek istersiniz? : ");
        int n = scanf.nextInt();

        //Dizi oluştur!
        int[] sayilar = new int[n];

        //Kullanıcıdan sayı al!
        for (int i=0; i<n; i++){
            System.out.println(i+1 +". sayıyı girin : ");
            sayilar[i] = scanf.nextInt();
        }

        System.out.println("Orjinal dizi: "+ Arrays.toString(sayilar));

        for (int i=0; i<sayilar.length/2; i++){
            int temp = sayilar[i];
            sayilar[i] = sayilar[sayilar.length-1-i];
            sayilar[sayilar.length-1-i] = temp;

        }
        System.out.println("Ters çevrilmiş hali : "+Arrays.toString(sayilar));



    }
}
