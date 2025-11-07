package org.example;

import java.util.Arrays;


//Basit Alfabetik Sıralama (ASCII’ye göre)

public class Algoritma15 {


        public static void main(String[] args) {
            String metin = "asdfghERTYHUJSDFGASDFG";

            // Metni karakter dizisine çevir
            char[] harfler = metin.toCharArray();

            // Karakterleri sıralıyoruz (ASCII sırasına göre)
            Arrays.sort(harfler);

            System.out.println("Sıralı: " + new String(harfler));
        }
}

//Ama burada dikkat et:
//
//Büyük harfler küçüklerden önce gelir, çünkü ASCII tablosunda A–Z karakterleri, a–z karakterlerinden küçüktür.
//Yani alfabetik gibi görünmez, çünkü karakter kodlarına göre sıralanıyor.
