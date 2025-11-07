package org.example;

import java.util.Scanner;


//Asal Sayı Kontrolü
public class Algoritma28 {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.print("Sayı gir: ");
            int n = sc.nextInt();

            boolean asal = true;
            for (int i = 2; i <= n / 2; i++) {
                if (n % i == 0) {
                    asal = false;
                    break;
                }
            }

            System.out.println(asal ? "Asal sayı" : "Asal değil");
        }
    }

    //Döngünün Mantığı:
//
//Asal sayı, 1 ve kendisi dışında hiçbir sayıya bölünemeyen sayıdır.
//
//Bu yüzden, i değişkenini 2’den başlayarak n/2’ye kadar döndürürüz.
//(çünkü bir sayının yarısından büyük hiçbir sayı o sayıyı bölemez.)

//********************

//n, i’ye tam bölünüyorsa (kalan 0 ise), demek ki n asal değildir.
//Bu durumda:
//
//asal = false yapılır.
//
//break komutuyla döngüden erken çıkılır (zaten asal olmadığını bulduk).

