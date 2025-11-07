package org.example;

import java.util.Scanner;

//Soru2: Kullanıcının konsol ekrandan 4 temel matematiksel işlemi yapabildiği bir program yazmanız bekleniyor.
// Program aşağıdaki özellikleri sağlamalıdır.
//Yapılabilecek temel işlemler: Toplama, Çıkarma, Çarpma, Bölme
//Kullanıcıya 4 işlemden birini seçeceği menüyü konsol ekrana yazdırın. Örneğin: 1-Toplama, 2-Çıkarma vb…
//Ardından kullanıcıdan 2 adet tamsayı tipinde sayı girmesini isteyin. Bu girilen iki sayıyı değişkenlerde saklayın.
//Seçilen işlem tipine göre matematiksel işlemi yapın ve konsol ekranına yazdırın.

public class Algoritma2 {
    public static void main(String[] args){
        int sayi1, sayi2, islemler;
        Scanner scanf = new Scanner(System.in);

        System.out.println("************");
        System.out.println("1-Toplama");
        System.out.println("2-Çıkarma");
        System.out.println("3-Çarpma");
        System.out.println("4-Bölme");
        System.out.println("************");

        System.out.println("Birinci sayiyi giriniz : ");
        sayi1 = scanf.nextInt();

        System.out.println("İkinci sayiyi giriniz : ");
        sayi2 = scanf.nextInt();

        System.out.println("Bir işlem seçiniz");
        islemler = scanf.nextInt();

        if(islemler ==1){
            System.out.println("Toplama isleminin sonucu : "+(sayi1+sayi2));
        }
        if(islemler ==2){
            System.out.println("Çıkarma isleminin sonucu : "+(sayi1-sayi2));
        }
        if(islemler ==3){
            System.out.println("Çarpma isleminin sonucu : "+(sayi1*sayi2));
        }
        if(islemler ==4){
            System.out.println("Bölme isleminin sonucu : "+(sayi1/sayi2));
        }
        else {
            System.out.println("Tanımlanmamış işlem");
        }
    }
}
