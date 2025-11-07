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
public class ornek_onemli {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        System.out.println("Kaç adet dizi üretmek istersiniz");
        int n = scanner.nextInt();
        int[] sayilar = new int[n];

        for (int i=0; i<sayilar.length; i++){
            sayilar[i]=random.nextInt(1000);
            System.out.println("Sayilar " + (i+1) + " : " +sayilar[i]);
        }

        double ortalama = ortalamaAl(sayilar);
        int enKucuk = enKucukSayiBul(sayilar);
        int enBuyuk = enBuyukSayiBul(sayilar);
        double enYakinSayi = ortalamayaYakinSayi(sayilar, ortalama);


        int range = enBuyuk - enKucuk;

        System.out.println("Dizinin ortalaması : "+ortalama);
        System.out.println("Dizideki en küçük sayı : "+enKucuk);
        System.out.println("Dizideki en büyük sayı : "+enBuyuk);
        System.out.println("Dizideki en büyük sayı ile en küçük sayının farkı : "+range);
        System.out.println("Dizideki ortalamya en yakın sayı : "+enYakinSayi);

        Arrays.sort(sayilar);
        System.out.println("Dizideki elemanların küçükten büyüğe sıralanmış hali : ");
        for (int i=0; i<sayilar.length; i++){
            System.out.println(sayilar[i]);
        }



        System.out.println("Dizideki ortalamadan büyük sayılar : ");
        int ustSayac =0;
        for (int i=0; i<sayilar.length; i++){
            if (sayilar[i]>ortalama){
                System.out.println(sayilar[i]);
                ustSayac++;
            }
        }
        if (ustSayac ==0){
            System.out.println("Dizide ortalamadan yüksek sayı yoktur!");
        }
        System.out.println("Dizideki ortalamadan küçük sayılar : " );
        int altSayac =0;
        for (int i=0; i<sayilar.length;i++){
            if (sayilar[i]<ortalama){
                System.out.println(sayilar[i]);
                altSayac++;
            }
        }
        if (altSayac==0){
            System.out.println("Dizide ortalamanın altında sayı yoktur!");
        }



    }
    public static double ortalamaAl(int[] dizi){
        double toplam=0;
        for (int i =0; i<dizi.length; i++){
            toplam+=dizi[i];
        }
        return toplam/dizi.length;
    }
    public static int enBuyukSayiBul(int[] dizi){
        int enBuyukSayi = dizi[0];
        for (int i=1; i<dizi.length; i++){
            if (dizi[i]>enBuyukSayi){
                enBuyukSayi = dizi[i];
            }
        }
        return enBuyukSayi;
    }

    public static int enKucukSayiBul(int[] dizi){
        int enKucukSayi = dizi[0];
        for (int i=1; i<dizi.length; i++){
            if (dizi[i]<enKucukSayi){
                enKucukSayi=dizi[i];
            }
        }
        return enKucukSayi;
    }

    public static double ortalamayaYakinSayi(int[] dizi, double ortalama){
        int enYakin = dizi[0];
        double enYakinFark = Math.abs(dizi[0]-ortalama);
        for (int i=0; i<dizi.length; i++){
            double fark = Math.abs(dizi[i]-ortalama);
            if (fark<enYakinFark){
                enYakinFark = fark;
                enYakin = dizi[i];
            }
        }
        return enYakin;
    }
}
