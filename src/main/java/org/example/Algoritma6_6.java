package org.example;
import java.util.Arrays;
import java.util.Scanner;

//Hedef (String İşlem Programı)
//Kullanıcıdan kaç kelime gireceği sorulacak
//Kelimeler alınacak
//Tüm kelimeler küçük harfe çevrilecek (büyük/küçük farkı olmasın diye)
//Alfabetik sıralama yapılacak
//Ters çevirme yapılacak
//En kısa ve en uzun kelime bulunacak
//Tekrar etmek isteyip istemediği sorulacak
public class Algoritma6_6 {



        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            String devam;

            do {
                System.out.print("Kaç kelime gireceksiniz? ");
                int boyut = scanner.nextInt();
                scanner.nextLine(); // Enter'ı temizle

                String[] kelimeler = new String[boyut];

                // 1. Kelime girişi
                for (int i = 0; i < boyut; i++) {
                    System.out.print((i + 1) + ". kelimeyi girin: ");
                    kelimeler[i] = scanner.nextLine().toLowerCase(); // Küçük harfe çeviriyoruz
                }

                // 2. Orijinal kelimeler
                System.out.println("\nOrijinal kelimeler: " + Arrays.toString(kelimeler));

                // 3. Ters çevrilmiş kelimeler
                String[] tersKelimeler = tersDiziOlustur(kelimeler);
                System.out.println("Ters çevrilmiş dizi: " + Arrays.toString(tersKelimeler));

                // 4. Alfabetik sıralama
                String[] siraliKelimeler = kelimeler.clone();
                Arrays.sort(siraliKelimeler);
                System.out.println("Alfabetik sıralama: " + Arrays.toString(siraliKelimeler));

                // 5. En kısa ve en uzun kelime
                String enKisa = kelimeler[0];
                String enUzun = kelimeler[0];

                for (String kelime : kelimeler) {
                    if (kelime.length() < enKisa.length()) {
                        enKisa = kelime;
                    }
                    if (kelime.length() > enUzun.length()) {
                        enUzun = kelime;
                    }
                }

                System.out.println("En kısa kelime: " + enKisa);
                System.out.println("En uzun kelime: " + enUzun);

                // 6. Devam etmek ister misin?
                System.out.print("\nTekrar denemek ister misiniz? (e/h): ");
                devam = scanner.next();

            } while (devam.equalsIgnoreCase("e"));

            System.out.println("Program sonlandırıldı.");
        }

        // String diziyi ters çeviren metot
        public static String[] tersDiziOlustur(String[] dizi) {
            String[] yeniDizi = new String[dizi.length];
            for (int i = 0; i < dizi.length; i++) {
                yeniDizi[i] = dizi[dizi.length - 1 - i];
            }
            return yeniDizi;
        }


}

//Kaç kelime gireceksiniz? 4
//1. kelimeyi girin: Elma
//2. kelimeyi girin: armut
//3. kelimeyi girin: Muz
//4. kelimeyi girin: kivi

//Orijinal kelimeler: [elma, armut, muz, kivi]
//Ters çevrilmiş dizi: [kivi, muz, armut, elma]
//Alfabetik sıralama: [armut, elma, kivi, muz]
//En kısa kelime: muz
//En uzun kelime: armut
//Tekrar denemek ister misiniz? (e/h):