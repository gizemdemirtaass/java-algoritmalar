package org.example;

//String[] Dizisinde Kelime Sayma
//equals() metodu kullanıldı çünkü String karşılaştırmalarında == yerine equals() kullanmak doğrudur.
public class Algoritma7_3 {
        public static void main(String[] args) {
            String[] kelimeler = {"elma", "armut", "elma", "muz", "elma", "çilek"};
            String aranan = "elma";
            int sayac = 0;

            for (String kelime : kelimeler) {
                if (kelime.equals(aranan)) {
                    sayac++;
                }
            }

            System.out.println("\"" + aranan + "\" kelimesi " + sayac + " defa geçiyor.");
        }

}
