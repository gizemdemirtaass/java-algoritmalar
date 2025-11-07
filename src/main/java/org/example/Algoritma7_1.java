package org.example;

//char[] Dizisinde Harf Sayma
public class Algoritma7_1 {

        public static void main(String[] args) {
            char[] harfler = {'a', 'b', 'a', 'c', 'a', 'd'};
            char aranan = 'a';
            int sayac = 0;

            for (char harf : harfler) {
                if (harf == aranan) {
                    sayac++;
                }
            }

            System.out.println("'" + aranan + "' harfi " + sayac + " defa geçiyor.");
        }

}
