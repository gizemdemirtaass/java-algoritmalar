package org.example;

import java.util.Arrays;

//Bubble Sort algoritması ile sıralama

//
//Nasıl Çalışır?
//Dizi elemanları teker teker yan yana karşılaştırılır.
//Eğer soldaki eleman sağdakinden büyükse, yerleri değiştirilir.
//Bu işlem dizinin sonuna kadar devam eder.
//En büyük eleman sona “yükselmiş” olur.
//Aynı işlem kalan elemanlar için tekrar edilir.
//Her geçişte (turda) dizinin sonuna doğru en büyük eleman “oturtulur”.
public class Algoritma8 {
    public static void main(String[] args){
        int[] dizi ={5,1,4,2,8};
        int n = dizi.length;

        for (int i=0; i<n-1; i++){
            for (int j=0; j<n-i-1; j++){
                if(dizi[j]>dizi[j+1]){
                    int temp = dizi[j];
                    dizi[j] = dizi[j+1];
                    dizi[j+1]=temp;
                }
            }
        }
        System.out.println("Dizinin küçükten büyüğe doğru sıralanışı: "+ Arrays.toString(dizi));
    }
}
//1. Tur:
//
//5 > 1 → Yer değiştir: {1, 5, 4, 2, 8}
//
//5 > 4 → {1, 4, 5, 2, 8}
//
//5 > 2 → {1, 4, 2, 5, 8}
//
//5 < 8 → Değişiklik yok
//
//2. Tur:
//
//1 < 4 → Değişiklik yok
//
//4 > 2 → {1, 2, 4, 5, 8}
//
//4 < 5 → Değişiklik yok
//
//3. Tur:
//
//1 < 2 → Değişiklik yok
//
//2 < 4 → Değişiklik yok
//
//4. Tur:
//
//1 < 2 → Değişiklik yok
//
//Artık dizi sıralı: {1, 2, 4, 5, 8}