package org.example;
import java.util.Scanner;

//Kullanıcıdan Karakter Dizisi ve Harf Alan Program (char[] ile)
public class Algoritma7_2 {


        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.print("Kaç harf gireceksiniz? ");
            int n = scanner.nextInt();
            scanner.nextLine(); // satır sonunu temizle

            char[] harfler = new char[n];

            for (int i = 0; i < n; i++) {
                System.out.print((i + 1) + ". harfi girin: ");
                String giris = scanner.nextLine();
                if (giris.length() != 1) {
                    System.out.println("Lütfen sadece tek bir harf girin!");
                    i--; // geçersiz girişte döngüyü geri al
                    continue;
                }
                harfler[i] = giris.charAt(0);
            }

            System.out.print("Aranacak harfi girin: ");
            char aranan = scanner.nextLine().charAt(0);

            int sayac = 0;
            for (char harf : harfler) {
                if (harf == aranan) {
                    sayac++;
                }
            }

            System.out.println("'" + aranan + "' harfi " + sayac + " defa geçiyor.");
        }

}
