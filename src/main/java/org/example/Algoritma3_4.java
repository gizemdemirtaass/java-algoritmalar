package org.example;

import java.util.Random;
import java.util.Scanner;

//Kullanıcıdan kaç sayı üretileceğini alacak
//Rastgele sayılar üretecek ve hepsini gösterecek
//Ortalama, en küçük ve en büyük sayıyı bulacak
//Ortalamanın üstündeki sayıları listeleyecek
//Ortalamanın altındaki sayıları listeleyecek
//Ayrıca bu değerlerin kaç tane olduğunu da sayacak
//En büyük – en küçük farkını (“range”) gösterecek
//
public class Algoritma3_4 {
    public static void main(String[] args){
        Random rand = new Random();
        Scanner scanf = new Scanner(System.in);


        System.out.println("Kaç tane sayı üretelim? : ");
        int n = scanf.nextInt();
        System.out.println(n + " kadar sayı üreteceğiz");

        //Dizi oluşturduk!!
        int[] sayilar = new int[n];

        //Diziye sayı ata!!
        for (int i=0; i<sayilar.length;i++){
            sayilar[i] = rand.nextInt(1000);
        }
        //Diziyi ekrana yazdır!!
        System.out.println("Üretilen Sayılar: ");
        for (int i=0; i<sayilar.length;i++){
            System.out.println(sayilar[i]);
        }

        double ort = ortalama(sayilar);
        int enB = enBuyukBul(sayilar);
        int enK = enKucukBul(sayilar);
        int range = enB-enK;

        System.out.println("Ortalama : "+ort);
        System.out.println("En büyük sayı : "+enB);
        System.out.println("En küçük sayı : "+enK);
        System.out.println("Fark : "+range);

        System.out.println("Ortalamanın üzerindeki sayılar : ");
        int ustSayac=0;
        for (int i=0; i<sayilar.length; i++){
            if(sayilar[i]>ort){
                System.out.println(sayilar[i]);
                ustSayac++;
            }

        }
        if(ustSayac==0){
            System.out.println("Hiç bir sayı ortalamanın üzerinde değil!");
        }

        System.out.println("Ortalamanın altındaki sayılar : ");
        int altSayac=0;
        for (int i=0; i<sayilar.length; i++){
            if (sayilar[i]<ort){
                System.out.println(sayilar[i]);
                altSayac++;
            }
        }
        if (altSayac==0){
            System.out.println("Hiç bir sayı ortalamanın altında değil!");
        }

        System.out.println("**********");
        System.out.println("Ortalamanın üzerindeki sayıların adedi : "+ustSayac);
        System.out.println("Ortalamanın altındaki sayıların adedi : "+altSayac);


    }
    public static double ortalama(int[] dizi){
        double toplam =0;
        for (int i=0; i<dizi.length; i++){
            toplam+=dizi[i];
        }
        return toplam/dizi.length;
    }
    public static int enBuyukBul(int[] dizi){
        int enBuyuk=dizi[0];
        for (int i=1; i<dizi.length; i++){
            if (dizi[i]>enBuyuk){
                enBuyuk=dizi[i];
            }


        }
        return enBuyuk;
    }
    public static int enKucukBul(int[] dizi){
        int enKucuk = dizi[0];
        for (int i=1; i<dizi.length; i++){
            if (dizi[i]<enKucuk){
                enKucuk=dizi[i];
            }

        }
        return enKucuk;
    }
}
