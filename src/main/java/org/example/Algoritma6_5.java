package org.example;
import java.util.Arrays;
import java.util.Scanner;
//Hedef: Gelişmiş Dizi İşlemleri
//Programımız şunları yapacak:
//Kullanıcıdan kaç sayı gireceğini soracak
//Sayıları alacak
//Orijinal diziyi gösterecek
//Diziyi ters çevirecek
//Diziyi sıralayacak (küçükten büyüğe)
//En büyük ve en küçük elemanı gösterecek
//İsterse tekrar denemesini sağlayacak
public class Algoritma6_5 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            String devam;

            do {
                // 1. Dizi boyutu al
                System.out.print("Kaç sayı gireceksiniz? ");
                int boyut = scanner.nextInt();
                int[] sayilar = new int[boyut];

                // 2. Sayı girişleri
                for (int i = 0; i < boyut; i++) {
                    System.out.print((i + 1) + ". sayıyı girin: ");
                    sayilar[i] = scanner.nextInt();
                }

                // 3. Orijinal dizi
                System.out.println("\nOrijinal dizi: " + Arrays.toString(sayilar));

                // 4. Ters çevirme
                int[] tersDizi = tersDiziOlustur(sayilar);
                System.out.println("Ters çevrilmiş dizi: " + Arrays.toString(tersDizi));

                // 5. Sıralama
                int[] siraliDizi = sayilar.clone();
                Arrays.sort(siraliDizi);
                System.out.println("Küçükten büyüğe sıralanmış dizi: " + Arrays.toString(siraliDizi));

                // 6. En büyük ve en küçük eleman
                int enKucuk = siraliDizi[0];
                int enBuyuk = siraliDizi[siraliDizi.length - 1];
                System.out.println("En küçük sayı: " + enKucuk);
                System.out.println("En büyük sayı: " + enBuyuk);

                // 7. Tekrar etmek ister mi?
                System.out.print("\nTekrar denemek ister misiniz? (e/h): ");
                devam = scanner.next();

            } while (devam.equalsIgnoreCase("e"));

            System.out.println("Program sonlandırıldı.");
        }

        // Yeni ters dizi oluşturan metot
        public static int[] tersDiziOlustur(int[] dizi) {
            int[] yeniDizi = new int[dizi.length];
            for (int i = 0; i < dizi.length; i++) {
                yeniDizi[i] = dizi[dizi.length - 1 - i];
            }
            return yeniDizi;
        }
    }

//Kaç sayı gireceksiniz? 5
//1. sayıyı girin: 3
//2. sayıyı girin: 9
//3. sayıyı girin: -1
//4. sayıyı girin: 4
//5. sayıyı girin: 7

//Orijinal dizi: [3, 9, -1, 4, 7]
//Ters çevrilmiş dizi: [7, 4, -1, 9, 3]
//Küçükten büyüğe sıralanmış dizi: [-1, 3, 4, 7, 9]
//En küçük sayı: -1
//En büyük sayı: 9
//Tekrar denemek ister misiniz? (e/h):
