package org.example;
import java.util.*;
//Cümledeki tüm sesli harfleri ve kaç kez tekrarlandıklarını yazdırır
//Sonuçları alfabetik olarak sıralar
//Aynı işlemi sessiz harfler için de yapar
public class Algoritma11_4 {

        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Bir cümle girin: ");
            String cumle = input.nextLine().toLowerCase();

            // Türkçe sesli harfler
            String sesliler = "aeıioöuü";

            // Harfleri saymak için haritalar
            Map<Character, Integer> sesliHarfler = new HashMap<>();
            Map<Character, Integer> sessizHarfler = new HashMap<>();

            for (int i = 0; i < cumle.length(); i++) {
                char c = cumle.charAt(i);
                if (Character.isLetter(c)) {
                    if (sesliler.indexOf(c) != -1) {
                        sesliHarfler.put(c, sesliHarfler.getOrDefault(c, 0) + 1);
                    } else {
                        sessizHarfler.put(c, sessizHarfler.getOrDefault(c, 0) + 1);
                    }
                }
            }

            // Sesli harfleri alfabetik sıraya göre yazdır
            System.out.println("\n🔤 Sesli Harfler:");
            sesliHarfler.keySet().stream().sorted().forEach(harf ->
                    System.out.println("'" + harf + "' harfi: " + sesliHarfler.get(harf) + " kez")
            );

            // Sessiz harfleri alfabetik sıraya göre yazdır
            System.out.println("\n🔤 Sessiz Harfler:");
            sessizHarfler.keySet().stream().sorted().forEach(harf ->
                    System.out.println("'" + harf + "' harfi: " + sessizHarfler.get(harf) + " kez")
            );
        }
    }
//Bir cümle girin: Merhaba dünya!
//🔤 Sesli Harfler:
//'a' harfi: 3 kez
//'e' harfi: 1 kez
//'u' harfi: 1 kez
//
//🔤 Sessiz Harfler:
//'b' harfi: 2 kez
//'d' harfi: 1 kez
//'h' harfi: 1 kez
//'m' harfi: 1 kez
//'n' harfi: 1 kez
//'r' harfi: 1 kez
//'y' harfi: 1 kez
