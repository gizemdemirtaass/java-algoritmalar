package org.example;
import java.util.Scanner;

//Hem Scanner ile kullanıcı girişi alıyor, hem de StringBuilder ile ters çevirme işlemi yapılıyor.
public class Algoritma6_8 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Bir cümle girin: ");
            String cumle = scanner.nextLine();  // Tüm satırı alır

            // Ters çevirme işlemi
            String ters = new StringBuilder(cumle).reverse().toString();

            System.out.println("Orijinal cümle: " + cumle);
            System.out.println("Ters çevrilmiş hali: " + ters);
        }
    }

//Scanner.nextLine() kullandık çünkü kullanıcı birden fazla kelime veya boşluk içeren bir cümle girebilir.

//StringBuilder.reverse() Java’daki en pratik yollardan biridir.

