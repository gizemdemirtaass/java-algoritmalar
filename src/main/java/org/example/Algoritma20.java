package org.example;


//Dizideki 2. En Büyük Sayıyı Bul
public class Algoritma20 {

        public static void main(String[] args) {
            int[] dizi = {12, 45, 7, 89, 32, 89, 11};

            int enBuyuk = Integer.MIN_VALUE;
            int ikinci = Integer.MIN_VALUE;

            //for (int s : dizi) {
            //    if (s > enBuyuk) {
            //        ikinci = enBuyuk;
            //        enBuyuk = s;
            //    } else if (s > ikinci && s != enBuyuk) {
            //        ikinci = s;
            //    }
            //}
            for (int i=0; i<dizi.length; i++){
                int n = dizi[i];
                if (n> enBuyuk){
                    ikinci = enBuyuk;
                    enBuyuk = n;
                } else if (n> ikinci && n!=enBuyuk) {
                    ikinci = n;
                }
            }

            System.out.println("En büyük: " + enBuyuk);
            System.out.println("İkinci en büyük: " + ikinci);
        }
    }


