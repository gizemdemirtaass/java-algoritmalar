package org.example;

//Method kullanarak eleman sayısını bulma!!
public class Algoritma7_5 {

        public static void main(String[] args) {
            int[] sayilar = {3, 7, 3, 2, 9, 3, 7};
            int aranan = 3;
            int sayac = elemanSayisiniBul(sayilar, aranan);

            System.out.println(aranan + " sayısı " + sayac + " defa geçiyor.");
        }

        public static int elemanSayisiniBul(int[] dizi, int aranan) {
            int sayac = 0;
            for (int sayi : dizi) {
                if (sayi == aranan) {
                    sayac++;
                }
            }
            return sayac;

    }

}
