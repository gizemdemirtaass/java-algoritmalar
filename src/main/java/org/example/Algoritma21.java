package org.example;

import java.util.Arrays;

//N Tane Sayıyı Küçükten Büyüğe Sıralamadan Medyan Bul
public class Algoritma21 {

        public static void main(String[] args) {
            int[] dizi = {7, 1, 3, 9, 5};

            Arrays.sort(dizi);
            double medyan;
            int n = dizi.length;

            if (n % 2 == 0)
                medyan = (dizi[n / 2 - 1] + dizi[n / 2]) / 2.0;
            else
                medyan = dizi[n / 2];

            System.out.println("Medyan: " + medyan);
        }
    }



