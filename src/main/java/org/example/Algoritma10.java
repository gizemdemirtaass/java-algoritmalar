package org.example;
import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

//Binary Search
//Dizi sıralıysa doğru çalışır.
public class Algoritma10 {
    public static void main(String[] args){
        Scanner scanf = new Scanner(System.in);
        int [] dizi = {2,4,6,8,10};
        System.out.println("Dizi : "+Arrays.toString(dizi));
        System.out.println("Aranacak sayıyı giriniz : ");
        int aranan = scanf.nextInt();

        int sonuc = Arrays.binarySearch(dizi, aranan);
        if (sonuc>=0){
            System.out.println(aranan + " dizide bulundu ve aranan sayının indeksi : "+sonuc);
        }
        else {
            System.out.println(aranan + " sayı dizide bulunamadı!");
        }

    }
}


