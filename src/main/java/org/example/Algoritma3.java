package org.example;

import java.util.Random;

//Soru3: Rastgele sayılardan oluşmuş 100 elemanlık tamsayı dizisindeki
// tüm elemanların ortalamasını alacak programı geliştirin. Programı yazarken aşağıdaki özelliklere uygun yazınız.
//
//Rastgele oluşan 100 elemanlık sayı kümesi program yeniden her çalıştığında değişsin.
// Sabit elemanlı bir dizi vermeyin!
//Ortalama almayı sağlayacak kodu bir fonksiyon halinde tasarlayın.
// İçine diziyi girdi (input) olarak alsın.
//Ortalama alan fonksiyon ortalamayı ondalıklı sayı olarak döndürsün. (return) etsin.

public class Algoritma3 {
    public static void main(String[] args){
        int [] sayilar = new int[100]; //Rastgele sayilar

        for(int i=0; i<100;i++){
            Random rand = new Random(); // Her çalışmada farklı sonuçlar verir!
            int sayi = rand.nextInt(1000);
            sayilar[i] = sayi;
        }
        double ort = ortalama (sayilar);//ortalama fonksiyonuna gönderiyorsun ve sonucu yazdırıyorsun!
        System.out.println("ortalama : " + ort);

    }
    //Bu fonksiyon da mantık olarak doğru ama daha esnek yazmak istersin:
    //100 sabitini kullanmak yerine dizi.length kullanırsan, fonksiyon her boyutta diziyle çalışabilir.
    public static double ortalama(int[] dizi){
        double toplam = 0;
        for(int i = 0; i<100; i++){
            toplam+=dizi[i];
        }
        return toplam/100;
    }
}
