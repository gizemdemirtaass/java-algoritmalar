package org.example;
import java.util.Scanner;
//Sesli ve Sessiz Harfleri Ayırma
//Bu kod:
//Cümledeki sesli harfleri ayrı toplar.
//Sessiz harfleri ayrı toplar.
//Sonuçları ekrana yazdırır.
public class Algoritma11_1 {
       public static void main(String[] args){
           System.out.println("Bir cümle giriniz : ");
           Scanner scanner = new Scanner(System.in);
           String cumle = scanner.nextLine().toLowerCase();

           String sesliHarfler = "";
           String sessizHarfler = "";
           int sayac=0;

           String sesliler = "aeıioöuü";
           for (int i=0; i<cumle.length(); i++){
               char c = cumle.charAt(i);
               if(Character.isLetter(c)){
                   if (sesliler.indexOf(c)!=-1){
                       sesliHarfler += c +"";
                       sayac++;
                   }
                   else {
                       sessizHarfler += c +"";
                   }
               }
           }
           System.out.println("Sesli harfler : "+sesliHarfler.trim());
           System.out.println("Sessiz harfler : "+sessizHarfler.trim());
           System.out.println("Sesli harf sayısı : "+sayac);
       }
}
