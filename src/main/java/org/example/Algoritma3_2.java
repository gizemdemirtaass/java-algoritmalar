package org.example;

import java.util.Random;
import java.util.Scanner;

public class Algoritma3_2 {
    //Kullanıcıdan bir sayı istenir → örneğin "Kaç adet rastgele sayı üretmek istiyorsunuz?"
    //Kullanıcı 50 girerse → 50 elemanlı bir dizi oluşturulur.
    //0 ile 999 arasında 50 adet rastgele sayı üretilir.
    //Program:
    //Hepsini ekrana yazar,
    //Ortalamayı hesaplar,
    //En küçük ve en büyük değeri bulur.

    public static void main(String[] args){

        Scanner scanf = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Kaç adet rastgele sayı üretmek istiyorsunuz? : ");
        int n = scanf.nextInt();
        System.out.println("Kullanıcı " + n + " elemanlı bir dizi oluşturulur.");

        //Dizi oluştur!
        int[] sayilar = new int[n];

        //Diziye rastgele sayılar ata!
        for (int i=0; i<sayilar.length; i++){
            sayilar[i] = rand.nextInt(1000);
        }
        //Ekrana yazdır!
        for (int i=0; i<sayilar.length; i++){
            System.out.println(sayilar[i] + " ");
        }

        double ort = ortalama(sayilar);
        int enB = enBuyukBul(sayilar);
        int enK = enKucukBul(sayilar);

        System.out.println("Ortalama : "+ort);
        System.out.println("En büyük sayı : "+enB);
        System.out.println("En küçük sayı : "+enK);
    }

    public static double ortalama(int[] dizi){
        double toplam =0;
        for (int i=0; i<dizi.length;i++){
            toplam+=dizi[i];
        }
        return toplam/dizi.length;
    }
    public static int enBuyukBul(int[] dizi){
        int enBuyuk = dizi[0];
        for (int i=1; i<dizi.length; i++){
            if(dizi[i]>enBuyuk){
                enBuyuk=dizi[i];
            }
        }
        return enBuyuk;
    }
    public static int enKucukBul(int[] dizi){
        int enKucuk = dizi[0];
        for (int i=0; i<dizi.length; i++){
            if(dizi[i]<enKucuk){
                enKucuk = dizi[i];
            }
        }
        return enKucuk;
    }
}
