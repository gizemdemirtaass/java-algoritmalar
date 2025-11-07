package org.example;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
//Kod: Tekrar Eden Sesli Harfleri Gösterme
//Bu kod:
//Her sesli harfi kaç kez geçtiyse gösterir.
//Tekrar edenleri de listeler.
public class Algoritma11_2 {



        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Bir cümle girin: ");
            String cumle = input.nextLine().toLowerCase();

            String sesliler = "aeıioöuü";
            Map<Character, Integer> sesliSayac = new HashMap<>();

            for (int i = 0; i < cumle.length(); i++) {
                char c = cumle.charAt(i);
                if (sesliler.indexOf(c) != -1) {
                    sesliSayac.put(c, sesliSayac.getOrDefault(c, 0) + 1);
                }
            }

            System.out.println("Sesli harf tekrar sayıları:");
            for (Map.Entry<Character, Integer> entry : sesliSayac.entrySet()) {
                if (entry.getValue() > 1) {
                    System.out.println("'" + entry.getKey() + "' harfi: " + entry.getValue() + " kez");
                }
            }
        }


}
