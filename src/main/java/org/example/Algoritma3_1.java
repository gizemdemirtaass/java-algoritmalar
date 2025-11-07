package org.example;

import java.util.Random;

public class Algoritma3_1 {

    //100 elemanlı dizi oluşturur.
    //Her çalıştırmada farklı 0–999 arası sayılar üretir.
    //Bu sayıları ekrana tek satırda yazdırır.
    //Fonksiyonlar aracılığıyla:
    //Ortalama değerini hesaplar
    //En büyük sayıyı bulur
    //En küçük sayıyı bulur
    //Sonuçları konsola yazdırır.
    public static void main(String[] args){
        int[] sayilar = new int[100];
        Random rand = new Random();

        for (int i=0; i<sayilar.length;i++){
            sayilar[i] = rand.nextInt(1000);
        }
        for (int i=0; i<sayilar.length; i++){
            System.out.println(sayilar[i] + " ");

        }

        //Ortalama, en büyük ve en küçük sayıları bul
        double ort = ortalama(sayilar);
        int enBuyukSayi = enBuyukBul(sayilar);
        int enKucukSayi = enKucukBul(sayilar);

        //Sonuçları yazdır!!
        System.out.println("Ortalama : "+ort);
        System.out.println("En büyük sayı : "+enBuyukSayi);
        System.out.println("En küçük sayı : "+enKucukSayi);


    }
    //Ortalama Bul!
    public static double ortalama(int[] dizi){
        double toplam = 0;
        for (int i=0; i<dizi.length; i++){
            toplam+=dizi[i];
        }
        return toplam/dizi.length;
    }

    //En büyük sayıyı bul!
    public static int enBuyukBul(int[] dizi){
        int enBuyuk = dizi[0];
        for(int i=1; i<dizi.length; i++){
            if(dizi[i] > enBuyuk){
              enBuyuk = dizi[i];
            }
        }
        return enBuyuk;
    }

    //En küçük sayıyı bul!
    public static int enKucukBul(int[] dizi){
        int enKucuk = dizi[0];
        for (int i=0; i<dizi.length; i++){
            if (dizi[i]<enKucuk){
                enKucuk=dizi[i];
            }

        }
        return enKucuk;
    }


}
