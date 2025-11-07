package org.example;
import java.util.HashMap;
import java.util.Map;

//HashMap ile Tüm Elemanları Saymak
public class Algoritma7_4 {

    public static void main(String[] args) {
            int[] sayilar = {3, 7, 3, 2, 9, 3, 7};

            Map<Integer, Integer> frekanslar = new HashMap<>();

            for (int sayi : sayilar) {
                frekanslar.put(sayi, frekanslar.getOrDefault(sayi, 0) + 1);
            }

            for (Map.Entry<Integer, Integer> entry : frekanslar.entrySet()) {
                System.out.println(entry.getKey() + " sayısı " + entry.getValue() + " defa geçiyor.");
            }

    }

}
