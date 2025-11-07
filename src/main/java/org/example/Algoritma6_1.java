package org.example;
////Bir diziyi ters çevirme -FONKSİYONLU--RETURN SÜZ

import java.util.Arrays;

public class Algoritma6_1 {
    public static void main(String[] args){
        int[] sayilar = {1,2,3,4,5};
        System.out.println("Sayılar : "+ Arrays.toString(sayilar));

        tersCevirme(sayilar);
        System.out.println("Sayıların ters çevrilmiş hali : "+Arrays.toString(sayilar));

    }
    public static void tersCevirme(int[] dizi){
        for (int i=0; i<dizi.length/2; i++){
            int temp = dizi[i];
            dizi[i] = dizi[dizi.length-1-i];
            dizi[dizi.length-1-i] = temp;
        }
    }
}
