package org.example;

import java.util.Arrays;
import java.util.Scanner;

//Girilen cümledeki sesli harf sayısını bulma
public class Algoritma11 {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Bir cümle girin : " );
        String cumle = input.nextLine().toLowerCase();

        int sayac =0;
        String sesliHarfler = "";
        for (int i=0; i<cumle.length(); i++){
            char c = cumle.charAt(i);
            if("aeıioöuü".indexOf(c) != -1){
                sayac++;
                sesliHarfler +=c;

            }
        }

        System.out.println("Cümle içindeki sesli harfler : "+sesliHarfler);
        System.out.println("Cümlenin içinde sesli harf sayısı : "+sayac);
    }

}
//charAt() metodu, bir String (yani metin) içinde, belirtilen sıradaki tek bir karakteri döndürür.
//indexOf() → bir karakterin ya da kelimenin bir String içinde geçip geçmediğini
// ve nerede geçtiğini bulmak için kullanılır.


//BUNU KULLAN! -
//
//import java.util.*;
//
////Girilen cümledeki sesli ve sessiz harf sayısını bulma -BOŞLUK SAYMAZ!!
//public class Ornek {
//  public static void main(String[] args){
//      Scanner scanner = new Scanner(System.in);
//      System.out.print("Cümle giriniz : ");
//      String cumle = scanner.nextLine();
//      String sesliHarfler = "";
//      String sessizHarfler ="";
//      int sesliSayac=0;
//      int sessizSayac=0;
//
//      char[] harfler = cumle.toCharArray();
//
//      for (int i=0; i< harfler.length; i++){
//          char c = harfler[i];
//          if (Character.isLetter(c)){
//              if("aeıioöuü".indexOf(c) != -1){
//                  sesliHarfler +=c;
//                  sesliSayac++;
//              }
//          }
//
//      }
//      for (int i=0; i<harfler.length; i++){
//          char n = harfler[i];
//          if (Character.isLetter(n)){
//              if("aeıioöuü".indexOf(n) == -1){
//                  sessizHarfler +=n;
//                  sessizSayac++;
//              }
//          }
//      }
//      System.out.println("Sesli harflerin sayısı : "+sesliSayac);
//      System.out.println("Cümledeki sesli harfler : "+sesliHarfler);
//
//      System.out.println("Sessiz harflerin sayısı : "+sessizSayac);
//      System.out.println("Cümledeki sessiz harfler : "+sessizHarfler);
//  }
//
//
//}