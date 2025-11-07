package org.example;

import java.util.Scanner;


//Girilen Kelimenin Permütasyonlarını Oluştur

public class Algoritma24 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Kelime gir: ");
            String kelime = sc.nextLine();
            permute("", kelime);
        }

        static void permute(String prefix, String kalan) {
            if (kalan.length() == 0)
                System.out.println(prefix);
            else {
                for (int i = 0; i < kalan.length(); i++) {
                    permute(prefix + kalan.charAt(i),
                            kalan.substring(0, i) + kalan.substring(i + 1));
                }
            }
        }
    }


