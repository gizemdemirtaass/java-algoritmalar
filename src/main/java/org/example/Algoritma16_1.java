package org.example;

import java.util.Arrays;
import java.util.Scanner;

//kelimeleri tek satırda, alfabetik sırada yazdıran kod
public class Algoritma16_1 {


        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Bir cümle girin: ");
            String cumle = input.nextLine();

            // Noktalama işaretlerini kaldır (isteğe bağlı)
            cumle = cumle.replaceAll("[^a-zA-ZçğıöşüÇĞİÖŞÜ\\s]", "");

            // Cümleyi kelimelere ayır
            String[] kelimeler = cumle.toLowerCase().split("\\s+");

            // Alfabetik olarak sırala
            Arrays.sort(kelimeler);

            // Sonucu tek satırda yazdır
            System.out.println("Kelimeler alfabetik sırada:");
            System.out.println(String.join(" ", kelimeler));
        }
    }


