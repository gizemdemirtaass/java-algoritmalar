package org.example;
import java.util.*;

//Hedef (String İşlem Programı)
//Kullanıcıdan kaç kelime gireceği sorulacak
//Kelimeler alınacak
//Tüm kelimeler küçük harfe çevrilecek (büyük/küçük farkı olmasın diye)
//Alfabetik sıralama yapılacak
//Ters çevirme yapılacak
//En kısa ve en uzun kelime bulunacak
//Tekrar etmek isteyip istemediği sorulacak
//Harf sayısına göre sıralama
//
//Kelimeleri tersten yazma (örneğin: elma → amle)
//
//Sesli/ sessiz harf sayısı bulma
//
//Aynı kelimeleri filtreleme (aynı kelime birden çok yazılmışsa silme)
public class Algoritma6_7 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            String devam;

            do {
                System.out.print("Kaç kelime gireceksiniz? ");
                int boyut = scanner.nextInt();
                scanner.nextLine(); // Enter temizleme

                String[] kelimeler = new String[boyut];

                for (int i = 0; i < boyut; i++) {
                    System.out.print((i + 1) + ". kelimeyi girin: ");
                    kelimeler[i] = scanner.nextLine().toLowerCase();
                }

                // Orijinal kelimeler
                System.out.println("\nOrijinal kelimeler: " + Arrays.toString(kelimeler));

                // 1. Ters çevrilmiş kelimeler
                String[] tersKelimeler = tersDiziOlustur(kelimeler);
                System.out.println("Ters çevrilmiş dizi: " + Arrays.toString(tersKelimeler));

                // 2. Alfabetik sıralama
                String[] alfabetikSirali = kelimeler.clone();
                Arrays.sort(alfabetikSirali);
                System.out.println("Alfabetik sıralama: " + Arrays.toString(alfabetikSirali));

                // 3. Harf sayısına göre sıralama
                String[] uzunlukSirali = kelimeler.clone();
                Arrays.sort(uzunlukSirali, Comparator.comparingInt(String::length));
                System.out.println("Harf sayısına göre sıralama: " + Arrays.toString(uzunlukSirali));

                // 4. En kısa ve en uzun kelimeler
                String enKisa = kelimeler[0];
                String enUzun = kelimeler[0];
                for (String kelime : kelimeler) {
                    if (kelime.length() < enKisa.length()) enKisa = kelime;
                    if (kelime.length() > enUzun.length()) enUzun = kelime;
                }
                System.out.println("En kısa kelime: " + enKisa);
                System.out.println("En uzun kelime: " + enUzun);

                // 5. Kelimeleri tersten yazma
                System.out.print("Kelimelerin tersten yazılışları: ");
                for (String kelime : kelimeler) {
                    System.out.print(tersYaz(kelime) + " ");
                }
                System.out.println();

                // 6. Her kelimedeki sesli harf sayısı
                System.out.println("Her kelimedeki sesli harf sayısı:");
                for (String kelime : kelimeler) {
                    System.out.printf("%s : %d\n", kelime, sesliHarfSayisi(kelime));
                }

                // 7. Aynı kelimeleri filtrele (benzersiz yap)
                Set<String> benzersizKelimeler = new LinkedHashSet<>(Arrays.asList(kelimeler));
                System.out.println("Benzersiz kelimeler: " + benzersizKelimeler);

                // Tekrar isteği
                System.out.print("\nTekrar denemek ister misiniz? (e/h): ");
                devam = scanner.next();

            } while (devam.equalsIgnoreCase("e"));

            System.out.println("Program sonlandırıldı.");
        }

        // Diziyi ters çeviren metot
        public static String[] tersDiziOlustur(String[] dizi) {
            String[] yeniDizi = new String[dizi.length];
            for (int i = 0; i < dizi.length; i++) {
                yeniDizi[i] = dizi[dizi.length - 1 - i];
            }
            return yeniDizi;
        }

        // Kelimeyi tersten yazan metot
        public static String tersYaz(String kelime) {
            return new StringBuilder(kelime).reverse().toString();
        }

        // Sesli harf sayısını bulan metot (Türkçe sesliler)
        public static int sesliHarfSayisi(String kelime) {
            int sayi = 0;
            String sesliler = "aeıioöuü";

            for (char c : kelime.toCharArray()) {
                if (sesliler.indexOf(c) != -1) {
                    sayi++;
                }
            }
            return sayi;
        }

}


//Kaç kelime gireceksiniz? 7
//1. kelimeyi girin: elma
//2. kelimeyi girin: armut
//3. kelimeyi girin: muz
//4. kelimeyi girin: kivi
//5. kelimeyi girin: armut
//6. kelimeyi girin: portakal
//7. kelimeyi girin: çilek

//Orijinal kelimeler: [elma, armut, muz, kivi, armut, portakal, çilek]
//Ters çevrilmiş dizi: [çilek, portakal, armut, kivi, muz, armut, elma]
//Alfabetik sıralama: [armut, armut, çilek, elma, kivi, muz, portakal]
//Harf sayısına göre sıralama: [muz, kivi, elma, armut, armut, çilek, portakal]
//En kısa kelime: muz
//En uzun kelime: portakal
//Kelimelerin tersten yazılışları: amle tumra zum ivik tumra lakatrop kelİç
//Her kelimedeki sesli harf sayısı:
//elma : 2
//armut : 2
//muz : 1
//kivi : 2
//armut : 2
//portakal : 4
//çilek : 2
//Benzersiz kelimeler: [elma, armut, muz, kivi, portakal, çilek]
//
//Tekrar denemek ister misiniz? (e/h):