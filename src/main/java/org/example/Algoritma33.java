package org.example;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

//Frekans Tablosu (Dizide Hangi Sayı Kaç Defa Tekrar Ediyor?)
//
//Her sayının kaç kez geçtiğini bul.
//
//🔍 Mantık:
//
//Her elemanı kontrol et,
//
//Sayıları HashMap içinde tut (key = sayı, value = kaç kez geçti).
public class Algoritma33 {

        public static void main(String[] args) {
            int[] sayilar = {2, 3, 2, 5, 3, 2, 7};
            HashMap<Integer, Integer> frekans = new HashMap<>();

            //for (int s : sayilar) {
            //    frekans.put(s, frekans.getOrDefault(s, 0) + 1);
            //}
            for (int i = 0; i < sayilar.length; i++) {
                int s = sayilar[i];
                frekans.put(s, frekans.getOrDefault(s, 0) + 1);
            }


            //System.out.println("Sayıların Frekansı:");
            //for (int key : frekans.keySet()) {
            //    System.out.println(key + " → " + frekans.get(key) + " kez");
            //}
            System.out.println("Sayıların Frekansı:");
            List<Integer> anahtarlar = new ArrayList<>(frekans.keySet());

            for (int i = 0; i < anahtarlar.size(); i++) {
                int key = anahtarlar.get(i);
                System.out.println(key + " → " + frekans.get(key) + " kez");
            }
        }
    }


