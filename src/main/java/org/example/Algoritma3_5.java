package org.example;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

//Kullanıcıdan kaç sayı üretileceğini alacak
//Rastgele sayılar üretecek ve hepsini gösterecek
//Ortalama, en küçük ve en büyük sayıyı bulacak
//Ortalamanın üstündeki sayıları listeleyecek
//Ortalamanın altındaki sayıları listeleyecek
//Ayrıca bu değerlerin kaç tane olduğunu da sayacak
//En büyük – en küçük farkını (“range”) gösterecek
//Sayıları küçükten büyüğe sıralayabilir,
//Ortalamaya en yakın sayıyı da bulabiliriz.
public class Algoritma3_5 {
    public static void main(String[] args){
        Scanner scanf = new Scanner(System.in);
        Random rand = new Random();

        System.out.println("Kaç tane sayi üretmek istersin? : ");
        int n = scanf.nextInt();
        System.out.println(n + "adet sayı üretilecek");
        //Dizi oluşturma
        int[] sayilar = new int[n];

        //Diziye rastgele sayılar ata(0-999 arası)!
        for (int i=0; i<sayilar.length; i++){
            sayilar[i]=rand.nextInt(1000);
        }

        System.out.println("Üretilen sayilar: ");
        for (int i=0; i<sayilar.length; i++){
            System.out.println(sayilar[i]);
        }

        double ort = ortalama(sayilar);
        int enBuyukSayi = enBuyukBul(sayilar);
        int enKucukSayi = enKucukBul(sayilar);
        int range = enBuyukSayi - enKucukSayi;

        System.out.println("Sayıların ortalaması : "+ort);
        System.out.println("Sayıların en büyüğü : "+enBuyukSayi);
        System.out.println("Sayıların en küçüğü : "+enKucukSayi);
        System.out.println("En büyük sayı ile en küçük sayının farkı : "+range);


        System.out.println("Ortalamanın üzerindeki sayilar : ");
        int ustSayac = 0;
        int altsayac = 0;
        for (int i = 0; i<sayilar.length; i++){
            if(sayilar[i]>ort){
                System.out.println(sayilar[i]);
                ustSayac++;
            }

        }
        if (ustSayac == 0){
            System.out.println("Ortalamanın üzerinde sayı yoktur!");
        }
        System.out.println("Ortalamanın altındaki sayılar : ");
        for (int i=0; i<sayilar.length; i++){
            if (sayilar[i]<ort){
                System.out.println(sayilar[i]);
                altsayac++;
            }
        }
        if (altsayac == 0){
            System.out.println("Ortalamanın altında sayılar yoktur");
        }

        System.out.println("Ortalamanın üstündeki sayıların adedi: "+ustSayac);
        System.out.println("Ortalamanın altındaki sayıların adedi: "+altsayac);

        //Diziyi küçükten büyüğe sıralama!
        Arrays.sort(sayilar);
        System.out.println("Küçükten büyüğe doğru sıralanmış sayılar: ");
        for (int i  = 0; i<sayilar.length; i++){
            System.out.println(sayilar[i]);
        }
        //Ortalamaya en yakın sayıyı bul!
        int ortalamaEnYakinOlan = ortalamayaEnYakin(sayilar, ort);
        System.out.println("Ortalamaya en Yakın Sayı : "+ortalamaEnYakinOlan);

    }


    public static double ortalama(int[] dizi){
        double toplam=0;
        for (int i =0; i<dizi.length; i++){
            toplam+=dizi[i];
        }
        return toplam/dizi.length;
    }
    public static int enBuyukBul(int[] dizi){
        int enBuyuk=dizi[0];
        for (int i =1; i<dizi.length; i++){
            if (dizi[i]>enBuyuk){
                enBuyuk= dizi[i];
            }
        }
        return enBuyuk;
    }
    public static int enKucukBul(int[] dizi){
        int enKucuk = dizi[0];
        for (int i=1; i<dizi.length; i++){
            if (dizi[i]<enKucuk){
                enKucuk= dizi[i];
            }
        }
        return enKucuk;
    }

    public static int ortalamayaEnYakin(int[] dizi, double orta){
        double enKucukFark = Math.abs(dizi[0]-orta);
        int enYakin = dizi[0];
        for (int i=1; i<dizi.length; i++){
            double fark = Math.abs(dizi[i]-orta);
            if (fark < enKucukFark){
                enKucukFark = fark;
                enYakin = dizi[i];
            }
        }
        return enYakin;
    }
}
