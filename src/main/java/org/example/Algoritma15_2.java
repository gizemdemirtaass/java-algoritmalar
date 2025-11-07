package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


//Gelişmiş Versiyon (Büyük harfleri koruyarak alfabetik sırala)
//
//Eğer hem “A–Z” hem “a–z” karışık halde varsa, ama sıralama alfabetik olmalı,
//ve sonrasında orijinal harf büyüklükleri korunmalı diyorsan:

public class Algoritma15_2 {

        public static void main(String[] args) {
            String metin = "asdfghERTYHUJSDFGASDFG";

            // 1️⃣ String'i karakter listesine çevir
            List<Character> liste = new ArrayList<>();
            for (char c : metin.toCharArray()) {
                liste.add(c);
            }

            // 2️⃣ Harf duyarsız karşılaştırma ile sırala

            Collections.sort(liste, (a, b) -> Character.toLowerCase(a) - Character.toLowerCase(b));

            // 3️⃣ Tekrar stringe çevir
            StringBuilder sonuc = new StringBuilder();
            for (char c : liste) sonuc.append(c);

            System.out.println("Alfabetik sıralama (büyük/küçük korundu): " + sonuc);
        }
    }


    //Ekstra Bilgi
//
//Java’da sıralama için:
//
//Arrays.sort() → dizi sıralar (char[], int[], vs.)
//
//Collections.sort() → liste sıralar (List<T>)
//
//Karşılaştırma mantığını değiştirmek istersen Comparator kullanırsın:

// KOD : Collections.sort(liste, (a, b) -> Character.compare(Character.toLowerCase(a), Character.toLowerCase(b)));

//| Hedef                        | Çözüm                               | Fonksiyon                 |
//| ---------------------------- | ----------------------------------- | ------------------------- |
//| ASCII’ye göre sıralama       | `Arrays.sort(char[])`               | Basit ama alfabetik değil |
//| Alfabetik (case-insensitive) | `toLowerCase()` + `Arrays.sort()`   | Gerçek alfabetik          |
//| Büyük harfleri koruyarak     | `Collections.sort()` + `Comparator` | Profesyonel çözüm         |

