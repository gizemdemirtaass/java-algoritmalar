package org.example;

import java.util.Arrays;
import java.util.Scanner;

//Kullanıcıdan cümle alınıyor.
//
//Noktalama işaretleri temizleniyor (isteğe bağlı, harf dışı karakterleri kaldırır).
//
//Cümle boşluklardan bölünerek kelimelere ayrılıyor.
//
//Arrays.sort() ile alfabetik sıralama yapılıyor.
//
//Sıralanan kelimeler ekrana yazdırılıyor.


//kullanıcının girdiği bir cümledeki kelimeleri alfabetik sıraya dizen basit bir Java örneği
public class Algoritma16 {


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

            // Sonucu yazdır
            System.out.println("Kelimeler alfabetik sırada:");
            //for (String kelime : kelimeler) {
            //    System.out.println(kelime);
            //}
            for (int i = 0; i < kelimeler.length; i++) {
                System.out.println(kelimeler[i]);
            }

        }
    }


