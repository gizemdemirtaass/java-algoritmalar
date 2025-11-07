package org.example;
import java.util.Arrays;
import java.util.Scanner;

//Dizi Elemanlarının String Olması (Yazı Türü)
//
//Eğer sayı yerine metin (kelime, isim vs.) almak istiyorsan int[] yerine String[] kullanmalısın.
public class Algoritma6_4 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Kaç kelime gireceksiniz? ");
            int boyut = scanner.nextInt();
            scanner.nextLine(); // Enter'ı temizlemek için

            String[] kelimeler = new String[boyut];

            for (int i = 0; i < boyut; i++) {
                System.out.print((i + 1) + ". kelimeyi girin: ");
                kelimeler[i] = scanner.nextLine();
            }

            System.out.println("Orijinal dizi: " + Arrays.toString(kelimeler));

            tersCevirme(kelimeler);

            System.out.println("Ters çevrilmiş dizi: " + Arrays.toString(kelimeler));
        }

        public static void tersCevirme(String[] dizi) {
            for (int i = 0; i < dizi.length / 2; i++) {
                String temp = dizi[i];
                dizi[i] = dizi[dizi.length - 1 - i];
                dizi[dizi.length - 1 - i] = temp;
            }
        }


}

//Kaç kelime gireceksiniz? 3
//1. kelimeyi girin: elma
//2. kelimeyi girin: armut
//3. kelimeyi girin: muz

//Orijinal dizi: [elma, armut, muz]
//Ters çevrilmiş dizi: [muz, armut, elma]
