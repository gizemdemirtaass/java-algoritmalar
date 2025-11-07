package org.example;

import java.util.Scanner;

//Soru1: String tipinde sabit bir şifre değişkeni oluşturun.
// Örneğin: String password = “12345”; gibi. Ardından,
// kullanıcıdan klavyeden bir şifre girmesini isteyin.
// Girilen şifre ile değişkende tuttuğunuz değeri kıyaslayın.
// Eğer, iki değer birbirine eşitse ekrana “Giriş Başarılı!”,
// değilse “Giriş Başarısız” yazdırın.

public class Algoritma1 {
    public static void main (String[] args){
        String pass = "12345";
        System.out.println("Bir şifre giriniz: ");
        Scanner scanf = new Scanner(System.in);
        String userpass = scanf.nextLine();

        if (userpass.equals(pass)){
            System.out.println("Giriş başarılı");
        }
        else {
            System.out.println("Giriş başarısız");
        }

    }
}






