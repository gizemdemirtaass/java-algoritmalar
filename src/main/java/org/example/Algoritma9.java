package org.example;

import java.util.Arrays;
import java.util.Stack;

//Selection Sort algoritması ile sıralama
//
//Nasıl Çalışır?
//Diziyi baştan sona gezer.
//Her turda, kalan kısmın en küçük elemanını bulur.
//Onu, o turdaki ilk elemanla yer değiştirir.
//Sonraki turda ilk eleman sabit kalır, geri kalanı sıralamaya devam eder.
public class Algoritma9 {
    public static void main(String[] args){
        int[] dizi={29,10,14,37,13};
        System.out.println("Orijinal dizi : "+Arrays.toString(dizi));
        for (int i=0; i<dizi.length-1; i++){
            int minIndex = i;
            for (int j=i+1; j<dizi.length; j++){
                if (dizi[j] < dizi[minIndex]){
                    minIndex = j;

                }
            }
            int temp = dizi[minIndex];
            dizi[minIndex] = dizi[i];
            dizi[i] = temp;
        }
        System.out.println("Sıralı dizi : "+ Arrays.toString(dizi));
    }
}

//🔸 Küçük veri setleri için:
//
//Bubble Sort, Selection Sort ya da Insertion Sort gibi basit algoritmalar yeterlidir.
//
//Örneğin 100 elemanlık bir dizide fark pek belli olmaz.
//
//🔸 Büyük veri setleri için:
//
//Daha verimli algoritmalar gerekir:
//Merge Sort
//Quick Sort
//Java’nın kendi Arrays.sort() metodu (bu aslında hızlı ve optimize edilmiş bir algoritmadır)
