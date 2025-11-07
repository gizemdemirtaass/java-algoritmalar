package org.example;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;


public class Calisma {
   public static void main(String[] args){
       int[] dizi = {29,16,7,28,99};

       System.out.println("Orijinal dizi: "+Arrays.toString(dizi));

       for (int i=0; i<dizi.length-1; i++){
           int minIndex = i;
           for (int j=i+1; j<dizi.length; j++){
              if (dizi[j]<dizi[minIndex]){
                  minIndex = j;
              }

           }
           int temp = dizi[i];
           dizi[i] = dizi[minIndex];
           dizi[minIndex]=temp;
       }
       System.out.println("Ters Çevrilmiş Hali: "+Arrays.toString(dizi));
   }
}
