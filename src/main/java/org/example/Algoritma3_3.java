package org.example;

//Kullanıcıdan kaç sayı üretileceğini alacak
//Rastgele sayılar üretecek ve hepsini gösterecek
//Ortalama, en küçük ve en büyük sayıyı bulacak
//Ortalamanın üstündeki sayıları listeleyecek
//En büyük – en küçük farkını (“range”) gösterecek

import java.util.Random;
import java.util.Scanner;

public class Algoritma3_3 {
    public static void main(String[] args){
        Scanner scanf = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Kaç tane sayı üretmek istersiniz?");
        int n = scanf.nextInt();
        System.out.println(n + " adet sayı üretilecek");
        //Dizi oluştur!
        int[] sayilar = new int[n];

        //Diziyi rastgele oluşturma!
        for (int i=0; i<sayilar.length; i++){
            int sayi = rand.nextInt(1000);
            sayilar[i] = sayi;
        }


        //Ekrana yazdırma!
        for (int i=0; i<sayilar.length; i++){
            System.out.println(sayilar[i]);
        }

        double ort = ortalama(sayilar);
        int enB = enBuyukBul(sayilar);
        int enK= enKucukBul(sayilar);
        int fark = enB - enK;

        System.out.println("Sayıların Ortalaması : " +ort);
        System.out.println("Sayıların En Büyüğü : " +enB);
        System.out.println("Sayıların En Küçüğü : " +enK);
        System.out.println("En büyük ve en küçük sayıların farkı : "+fark);

        System.out.println("\nOrtalamanın üzerindeki sayilar:");
        int sayac=0;
        for (int i =0; i< sayilar.length; i++){
            if(sayilar[i]>ort){
                System.out.println(sayilar[i]);
                sayac++;
            }

        }
        if(sayac==0){
            System.out.println("Hiç bir sayi ortalamanın üzerinde değil!");
        }



    }
    public static double ortalama(int[] dizi){
        double toplam =0;
        for (int i=0; i<dizi.length; i++){
            toplam+= dizi[i];
        }
        return toplam/dizi.length;
    }
    public static int enBuyukBul(int[] dizi){
        int enBuyuk = dizi[0];
        for (int i=1; i<dizi.length; i++){
            if (dizi[i]>enBuyuk){
                enBuyuk=dizi[i];
            }
        }
        return enBuyuk;
    }

    public static int enKucukBul(int[] dizi){
        int enKucuk=dizi[0];
        for (int i=1; i< dizi.length; i++){
            if (dizi[i] < enKucuk){
                enKucuk = dizi[i];
            }
        }
        return enKucuk;
    }

}
