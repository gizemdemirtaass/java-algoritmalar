package org.example;
import java.util.Scanner;

//Bonus: Kullanıcıdan Alınan Girdilerle (Scanner)
//Dilersen kullanıcıdan dizi elemanlarını ve aranan kelime/harfi alarak da yapabiliriz. Örneğin:
//Kullanıcıdan kelime listesi ve aranan kelime alan versiyon:
public class Algoritma7_6 {

        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Kaç kelime gireceksiniz? ");
            int n = scanner.nextInt();
            scanner.nextLine(); // boşluğu yakala

            String[] kelimeler = new String[n];

            for (int i = 0; i < n; i++) {
                System.out.print((i + 1) + ". kelime: ");
                kelimeler[i] = scanner.nextLine();
            }

            System.out.print("Aranacak kelime: ");
            String aranan = scanner.nextLine();

            int sayac = 0;
            for (String kelime : kelimeler) {
                if (kelime.equalsIgnoreCase(aranan)) { // büyük-küçük harf duyarsız
                    sayac++;
                }
            }

            System.out.println("\"" + aranan + "\" kelimesi " + sayac + " defa geçiyor.");
        }
    }


