package org.example;

import java.util.Arrays;
import java.util.Scanner;

//Hedef: Gelişmiş Dizi İşlemleri
//Programımız şunları yapacak:
//Kullanıcıdan kaç sayı gireceğini soracak
//Sayıları alacak
//Orijinal diziyi gösterecek
//Diziyi ters çevirecek
//Diziyi sıralayacak (küçükten büyüğe)
//En büyük ve en küçük elemanı gösterecek
//İsterse tekrar denemesini sağlayacak
public class ornek_onemli1 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String devam;
        do {
            System.out.println("Kaç sayı gireceksiniz : ");
            int n = scanner.nextInt();
            int[] sayilar = new int[n];

            for (int i=0; i<sayilar.length; i++){
                System.out.println((i+1) + ". elamanı : " );
                sayilar[i] = scanner.nextInt();
            }
            System.out.println("Dizinin orijinal hali : "+ Arrays.toString(sayilar));

            int[] tersDizi = tersCevir(sayilar);
            System.out.println("Dizinin ters hali : "+Arrays.toString(sayilar));

            int enBuyukSayi = enBuyukBul(sayilar);
            enKucukBul(sayilar);
            System.out.println("Dizinin en büyük elemanı : "+enBuyukSayi);

            System.out.println("\nProgramı sonlandırmak ister misiniz?(e/h) : ");
            devam=scanner.next();

        }while (devam.equalsIgnoreCase("e"));

        System.out.println("Program sonlandırıldı");
    }
    public static int[] tersCevir(int[] dizi){
        for (int i=0; i<dizi.length/2; i++){
            int temp =dizi[i];
            dizi[i] = dizi[dizi.length-1-i];
            dizi[dizi.length-1-i] = temp;
        }
        return dizi;
    }

    public static int enBuyukBul(int[] dizi){
        int enBuyuk=dizi[0];
        for (int i=1; i<dizi.length;i++){
            if (dizi[i]>enBuyuk){
                enBuyuk = dizi[i];
            }
        }
        return enBuyuk;
    }

    public static void enKucukBul(int[] dizi){
        int enKucuk=dizi[0];
        for (int i=1; i<dizi.length; i++){
            if (dizi[i]<enKucuk){
                enKucuk=dizi[i];
            }
        }
        System.out.println("Dizinin en kücük elemanı : "+enKucuk);
    }
}
