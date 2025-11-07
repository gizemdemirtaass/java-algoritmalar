package org.example;
import java.util.*;

//Sesli ve sessiz harfleri ayırır
//Kaç kez tekrarlandıklarını sayar
//Alfabetik sıralama ile ekrana yazdırır
//En çok tekrar eden harfi bulur
//Sesli ve sessiz harf oranlarını yüzde (%) olarak gösterir
//Türkçeye özel harfleri destekler (ç, ğ, ş gibi)
public class Algoritma11_5 {


        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Bir cümle girin: ");
            String cumle = input.nextLine().toLowerCase();

            // Türkçe sesli harfler
            String sesliKarakterler = "aeıioöuü";
            // Türk alfabesindeki sessiz harfler (ç, ğ, ş dahil)
            String sessizKarakterler = "bcçdfgğhjklmnprsştvyzqxw"; // x ve q nadir olsa da dahil

            Map<Character, Integer> sesliHarfler = new HashMap<>();
            Map<Character, Integer> sessizHarfler = new HashMap<>();

            int toplamHarf = 0;

            for (char c : cumle.toCharArray()) {
                if (Character.isLetter(c)) {
                    toplamHarf++;
                    if (sesliKarakterler.indexOf(c) != -1) {
                        sesliHarfler.put(c, sesliHarfler.getOrDefault(c, 0) + 1);
                    } else if (sessizKarakterler.indexOf(c) != -1) {
                        sessizHarfler.put(c, sessizHarfler.getOrDefault(c, 0) + 1);
                    }
                }
            }

            System.out.println("\n🔤 Alfabetik Sıralanmış Sesli Harfler:");
            yazdirAlfabetik(sesliHarfler);

            System.out.println("\n🔤 Alfabetik Sıralanmış Sessiz Harfler:");
            yazdirAlfabetik(sessizHarfler);

            System.out.println("\n⭐ En Çok Tekrar Eden Harf(ler):");
            harfleriBulEnCokTekrarla(sesliHarfler, sessizHarfler);

            System.out.println("\n📊 Sesli/Sessiz Harf Yüzdesi:");
            oranlariYazdir(sesliHarfler, sessizHarfler, toplamHarf);
        }

        // Alfabetik sıralı harfleri ve tekrar sayılarını yazdıran metod
        private static void yazdirAlfabetik(Map<Character, Integer> harfMap) {
            harfMap.keySet().stream()
                    .sorted()
                    .forEach(harf -> System.out.println("'" + harf + "' harfi: " + harfMap.get(harf) + " kez"));
        }

        // En çok tekrar eden harf veya harfleri bulur
        private static void harfleriBulEnCokTekrarla(Map<Character, Integer> sesliler, Map<Character, Integer> sessizler) {
            Map<Character, Integer> tumHarfler = new HashMap<>();
            tumHarfler.putAll(sesliler);
            tumHarfler.putAll(sessizler);

            int max = tumHarfler.values().stream().max(Integer::compare).orElse(0);

            tumHarfler.entrySet().stream()
                    .filter(entry -> entry.getValue() == max)
                    .forEach(entry -> System.out.println("'" + entry.getKey() + "' harfi: " + entry.getValue() + " kez"));
        }

        // Sesli ve sessiz harf yüzdelerini hesaplayıp yazdıran metod
        private static void oranlariYazdir(Map<Character, Integer> sesliler, Map<Character, Integer> sessizler, int toplam) {
            int toplamSesli = sesliler.values().stream().mapToInt(Integer::intValue).sum();
            int toplamSessiz = sessizler.values().stream().mapToInt(Integer::intValue).sum();

            double sesliOran = toplam == 0 ? 0 : (100.0 * toplamSesli / toplam);
            double sessizOran = toplam == 0 ? 0 : (100.0 * toplamSessiz / toplam);

            System.out.printf("Sesli harf oranı: %.2f%%\n", sesliOran);
            System.out.printf("Sessiz harf oranı: %.2f%%\n", sessizOran);
        }
    }

//Bir cümle girin: Şu güzel dünyada yaşamak ne güzel!

//🔤 Alfabetik Sıralanmış Sesli Harfler:
//'a' harfi: 4 kez
//'e' harfi: 2 kez
//'u' harfi: 2 kez
//'ü' harfi: 1 kez
//
//🔤 Alfabetik Sıralanmış Sessiz Harfler:
//'d' harfi: 2 kez
//'g' harfi: 1 kez
//'l' harfi: 2 kez
//'m' harfi: 1 kez
//'n' harfi: 2 kez
//'r' harfi: 1 kez
//'ş' harfi: 2 kez
//'y' harfi: 2 kez
//'z' harfi: 2 kez
//
//⭐ En Çok Tekrar Eden Harf(ler):
//'a' harfi: 4 kez
//
//📊 Sesli/Sessiz Harf Yüzdesi:
//Sesli harf oranı: 47.62%
//Sessiz harf oranı: 52.38%
