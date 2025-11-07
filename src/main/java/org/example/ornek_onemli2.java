package org.example;

import java.util.Arrays;
import java.util.Scanner;

//Kullanıcıdan Karakter Dizisi ve Harf Alan Program (char[] ile)
public class ornek_onemli2{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String devam;
        do{

            System.out.print("Kaç adet karakter girmek istersiniz : ");
            int n = scanner.nextInt();
            scanner.nextLine();

            char[] harfler = new char[n];
            for (int i=0; i< harfler.length; i++){
                System.out.print((i+1) + ". eleman : ");
                harfler[i] = scanner.next().charAt(0);
            }
            System.out.println("Dizinin orijinal hali : "+Arrays.toString(harfler));
            System.out.print("Dizide hangi harfi aramak istersiniz ? ");
            char aranan = scanner.next().charAt(0);

            int adet = harfSayisi(harfler, aranan);
            System.out.print("Dizide aradığın harfin sayısı " + adet + " kadardır");


            System.out.print("\nProgram devam etsin mi(e/h) : " );
            devam = scanner.next();
        }while (devam.equalsIgnoreCase("e"));
        System.out.print("Program sonlandırıldı!");
    }
    public static int harfSayisi(char[] harfler, char aranan){

        int sayac =0;

        for (int i=0; i<harfler.length; i++){

            if (harfler[i] == aranan){
                sayac++;
            }
        }
        return sayac;
    }

}



