package org.example;
import java.util.Arrays;

//Binary Search
//Dizi sıralı değil!!

public class Algoritma10_1 {

        public static void main(String[] args) {
            int[] dizi = {14, 3, 8, 1, 10};  // Sıralı değil!
            int aranan = 10;

            // Önce dizi sıralanmalı
            Arrays.sort(dizi);  // Java'nın hızlı sıralayıcısı

            // Sonra binary search uygulanmalı
            int sonuc = Arrays.binarySearch(dizi, aranan);

            if (sonuc >= 0)
                System.out.println(aranan + " bulundu. İndeks: " + sonuc);
            else
                System.out.println(aranan + " bulunamadı.");
        }
    }

