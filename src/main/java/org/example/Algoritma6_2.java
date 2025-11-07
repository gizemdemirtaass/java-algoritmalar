package org.example;

import java.util.Arrays;

////Bir diziyi ters çevirme -FONKSİYONLU--RETURN LÜ
public class Algoritma6_2 {
    public static void main(String[] args){
        int[] sayilar = {1,2,3,4,5};
        System.out.println("Sayıların listesi :" + Arrays.toString(sayilar));

        int[] ters = tersCevirme(sayilar);
        System.out.println("Sayiların ters çevrilmiş hali: "+Arrays.toString(ters));


    }
    public static int[] tersCevirme(int[] dizi){
        for (int i=0; i<dizi.length-1-i; i++){
            int temp = dizi[i];
            dizi[i] = dizi[dizi.length-1-i];
            dizi[dizi.length-1-i] = temp;
        }
        return dizi; //Burada tüm diziyi döndürüyoruz! İstersek ilk elemanı döndürebiliriz!
    }
}
