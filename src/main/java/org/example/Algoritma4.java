package org.example;

//Dizideki en büyük ve en küçük sayıyı bul
public class Algoritma4 {
    public static void main(String[] args){
        int[] sayilar={45, 12, 89, 33, 7, 56, 90};

        int enKucuk = sayilar[0];
        int enBuyuk = sayilar[0];

        for (int i=0; i<sayilar.length; i++){
            if(sayilar[i]>enBuyuk){
                enBuyuk = sayilar[i];
            } else if (sayilar[i]<enKucuk) {
                enKucuk = sayilar[i];
            }
        }
        System.out.println("Dizideki en büyük sayı : "+enBuyuk);
        System.out.println("Dizideki en küçük sayı : "+enKucuk);
    }
}
