package org.example;

import java.util.Arrays;


//Harf Duyarsız (Case-Insensitive) Alfabetik Sıralama

//“A” ile “a” eşit kabul edilsin, sadece alfabetik sıraya göre dizilsin.

public class Algoritma15_1 {



        public static void main(String[] args) {
            String metin = "asdfghERTYHUJSDFGASDFG";

            // Tüm harfleri küçük harfe çevir (veya büyük harfe)
            char[] harfler = metin.toLowerCase().toCharArray();

            Arrays.sort(harfler);

            System.out.println("Alfabetik sıralama (case-insensitive): " + new String(harfler));
        }
    }


//Bu artık gerçek alfabetik sıralama gibi davranır.
//Büyük–küçük farkı kalktığı için “alfabetik mantık” korunur ✅