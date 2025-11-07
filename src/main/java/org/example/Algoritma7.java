package org.example;

import java.util.Arrays;
import java.util.Scanner;

//Bir dizide belirli bir sayının kaç defa geçtiğini bulma
public class Algoritma7 {
    public static void main(String[] args){
        int[] sayilar = {3,7,3,2,9,3,7};
        Scanner scanf = new Scanner(System.in);
        System.out.println("Dizi : "+ Arrays.toString(sayilar));
        System.out.println("Diziden hangi sayıyı aramak istersiniz?");
        int aranan = scanf.nextInt();

        int sayac=0;
        for (int i=0; i<sayilar.length; i++){
            if(sayilar[i]==aranan){
                sayac++;
            }
        }
        System.out.println("Aramak istediğiniz rakam "+sayac+ " kadar bulunuyor!");

    }
}
