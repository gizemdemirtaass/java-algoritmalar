package org.example;

import java.util.Arrays;

//Bir diziyi ters çevirme

//İlk adım (i = 0):
//temp = sayilar[0] = 1 (ilk eleman)
//sayilar[0] = sayilar[4] = 5 (son elemanla yer değiştirildi)
//sayilar[4] = 1 (ilk eleman, son elemana taşındı)
//Dizimiz: {5, 2, 3, 4, 1}
//
//İkinci adım (i = 1):
//temp = sayilar[1] = 2
//sayilar[1] = sayilar[3] = 4
//sayilar[3] = 2
//Dizimiz: {5, 4, 3, 2, 1}


//
//Bu program, bir diziyi tersten yazdırmak için şu adımları izler:
//Orijinal diziyi yazdırır.
//for döngüsü ile diziyi tersine çevirir.
//temp değişkeni ile geçici değer saklanır.
//sayilar[i] ve sayilar[sayilar.length - 1 - i] yer değiştirir.
//Ters çevrilmiş diziyi yazdırır.
public class Algoritma6 {
    public static void main(String[] args){
        int[] sayilar = {1,2,3,4,5};
        System.out.println("Sayılar : "+Arrays.toString(sayilar));

        for (int i=0; i<sayilar.length/2; i++){
            int temp = sayilar[i];
            sayilar[i] = sayilar[sayilar.length-1-i]; //Ters çeviriyor!
            sayilar[sayilar.length-1-i] = temp; //Eski temp dataları atadık!
        }
        System.out.println("Sayıların ters hali : "+Arrays.toString(sayilar));
    }
}
