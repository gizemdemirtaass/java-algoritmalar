package org.example;

import java.util.HashMap;
import java.util.Scanner;


//Bir Metindeki En Çok Tekrar Eden Karakteri Bul

public class Algoritma25 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Metin gir: ");
            String metin = sc.nextLine().toLowerCase();

            HashMap<Character, Integer> sayac = new HashMap<>();

            for (char c : metin.toCharArray()) {
                if (c != ' ')
                    sayac.put(c, sayac.getOrDefault(c, 0) + 1);
            }

            char maxChar = ' ';
            int maxSay = 0;

            for (char c : sayac.keySet()) {
                if (sayac.get(c) > maxSay) {
                    maxSay = sayac.get(c);
                    maxChar = c;
                }
            }

            System.out.println("En çok geçen karakter: '" + maxChar + "' (" + maxSay + " kez)");
        }
    }


