package org.example;

//Dizideki sayıların ortalamasını hesaplama
public class Algoritma5 {
    public static void main(String[] args){
        int[] sayilar = {45,12,89,33,7,56,90};
        double ortalama=0;
        double toplam =0;

        for (int i =0; i<sayilar.length; i++){
            toplam+=sayilar[i];
            ortalama = (toplam/sayilar.length);

        }
        System.out.println("Sayıların toplamı: "+toplam);
        System.out.println("Sayıların ortalaması: "+ortalama);
    }

}

