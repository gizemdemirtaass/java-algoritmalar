package org.example;

//Ortalamaya En Yakın Sayıyı Bulma
//
//Dizideki elemanlardan ortalamaya en yakın olanı bul.
//
//🔍 Mantık:
//
//Önce ortalamayı bul.
//
//Her elemanın ortalamaya farkını al (|ortalama - sayı|).
//
//En küçük fark, en yakın sayıyı verir.
public class Algoritma32 {

        public static void main(String[] args) {
            int[] sayilar = {2, 9, 12, 20, 25};
            double ort = ortalama(sayilar);
            double minFark = Math.abs(sayilar[0] - ort);
            int enYakin = sayilar[0];

            for (int s : sayilar) {
                double fark = Math.abs(s - ort);
                if (fark < minFark) {
                    minFark = fark;
                    enYakin = s;
                }
            }

            System.out.println("Ortalama: " + ort);
            System.out.println("Ortalamaya en yakın sayı: " + enYakin);
        }

        static double ortalama(int[] dizi) {
            double toplam = 0;
            for (int s : dizi) toplam += s;
            return toplam / dizi.length;
        }
    }
// public static void main(String[] args){
//        int[] dizi ={10,20,40,60};
//
//
//
//        double orta = ortalama(dizi);
//        System.out.println("Sayıların ortalaması : "+orta);
//
//        int enYakinSayi = enYakinSayi(dizi, orta);
//        System.out.println("Sayıların ortalamasına en yakın sayı : "+enYakinSayi);
//    }
//
//    public static double ortalama (int[] sayilar){
//        double toplam=0;
//        for (int i=0; i<sayilar.length; i++){
//            toplam += sayilar[i];
//        }
//        return toplam/sayilar.length;
//    }
//
//    public static int enYakinSayi (int[] dizi, double orta){
//        int enYakin = dizi[0];
//        double fark = Math.abs(enYakin-orta);
//        for (int i=0; i<dizi.length; i++){
//            double yeniFark = Math.abs(dizi[i]-orta);
//            if (yeniFark<fark){
//                fark = yeniFark;
//                enYakin = dizi[i];
//            }
//        }
//        return enYakin;
//    }

