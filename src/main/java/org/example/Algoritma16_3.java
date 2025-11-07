package org.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

//String.CASE_INSENSITIVE_ORDER → büyük/küçük harf farkını dikkate almaz.
//
//Collections.reverseOrder(...) → sıralamayı tersine çevirir.
//
//Türkçe harfleri (ç, ğ, ı, ö, ş, ü) İngilizce sıralamaya göre değerlendirir.
//(Yani örneğin ç, c’den sonra değil, Unicode sırasına göre farklı bir yerde olabilir.)


//(İngilizce alfabesine göre) alfabetik sıralama ve ters sıralama yapan Java Kodu
public class Algoritma16_3 {


        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.print("Bir cümle girin: ");
            String cumle = input.nextLine();

            // Noktalama işaretlerini kaldır (isteğe bağlı)
            cumle = cumle.replaceAll("[^a-zA-ZçğıöşüÇĞİÖŞÜ\\s]", "");

            // Cümleyi kelimelere ayır
            String[] kelimeler = cumle.split("\\s+");

            // Alfabetik sırala (A → Z)
            Arrays.sort(kelimeler, String.CASE_INSENSITIVE_ORDER);

            System.out.println("\nKelimeler alfabetik sırada (A → Z):");
            //dizideki kelimeleri birleştirip aralarına boşluk koyarak tek bir string haline getiriyor.
            System.out.println(String.join(" ", kelimeler));

            // Ters alfabetik sırala (Z → A)
            Arrays.sort(kelimeler, Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));

            System.out.println("\nKelimeler ters alfabetik sırada (Z → A):");
            System.out.println(String.join(" ", kelimeler));
        }
    }

//import java.util.*;
//
////Kelimeleri alfabetik ve ters alfabetik sırala!
//public class Ornek {
//   public static void main(String[] args){
//       Scanner scanner = new Scanner(System.in);
//       System.out.print("Bir cümle giriniz : ");
//       String cumle = scanner.nextLine();
//
//       cumle = cumle.replaceAll("[^a-zA-ZçığöşüÇİĞÖŞÜ\\s]"," ");
//
//       String[] kelimeler = cumle.split("\\s+");
//
//       Arrays.sort(kelimeler,String.CASE_INSENSITIVE_ORDER);
//       System.out.println("Kelimelerin alfabetik sıralanışı : ");
//       for (int i=0; i< kelimeler.length; i++){
//           System.out.println(kelimeler[i] + " ");
//       }
//       System.out.println("Kelimelerin ters alfabetik sıralanışı : ");
//       Arrays.sort(kelimeler, Collections.reverseOrder(String.CASE_INSENSITIVE_ORDER));
//       for (int i=0; i< kelimeler.length; i++){
//           System.out.print(kelimeler[i] + " ");
//       }
//   }
//
//
//
//}
