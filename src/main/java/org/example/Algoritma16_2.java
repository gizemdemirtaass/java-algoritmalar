package org.example;

import java.util.Arrays;
import java.util.Scanner;


//büyük-küçük harf duyarlı (yani orijinal haliyle)
//kelimeleri orijinal halleriyle (büyük-küçük harf korunarak) alfabetik sıralayan Java kodu
public class Algoritma16_2 {



        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Bir cümle girin: ");
            String cumle = input.nextLine();

            // Noktalama işaretlerini kaldır (isteğe bağlı)
            cumle = cumle.replaceAll("[^a-zA-ZçğıöşüÇĞİÖŞÜ\\s]", "");

            // Cümleyi kelimelere ayır
            String[] kelimeler = cumle.split("\\s+");

            // Alfabetik olarak sırala (büyük-küçük farkını göz ardı ederek ama orijinal biçimi koruyarak)
            Arrays.sort(kelimeler, String.CASE_INSENSITIVE_ORDER);

            // Sonucu tek satırda yazdır
            System.out.println("Kelimeler alfabetik sırada:");
            System.out.println(String.join(" ", kelimeler));
        }
    }

//String.CASE_INSENSITIVE_ORDER → sıralama yaparken büyük/küçük harf farkını dikkate almaz.
