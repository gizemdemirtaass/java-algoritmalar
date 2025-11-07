package org.example;
//A palindromic string is a string(in some base) that is the same when written forwards or backwards.
//Check if given string is a palindrome or not. If the string is palindrome return "Yes" or if it's not return "No".
//ex
//input: "xox"
//output: Yes
//constraint: Assume that all the characters in the given string are lowercase

import java.util.Scanner;

public class Algoritma13 {
    public static void main(String[] args){
        System.out.println("Bir kelime giriniz : ");
        Scanner scanner = new Scanner(System.in);
        String kelime = scanner.nextLine().toLowerCase();

        String ters = "";
        for (int i=kelime.length()-1; i>=0; i--){

                ters += kelime.charAt(i);

        }
        if (kelime.equals(ters)){
            System.out.println("Yes");
        }
        else {
            System.out.println("No");
        }

    }
}

//BURADAKİ GİBİ YAP!!
//import java.util.*;
//
//public class Ornek {
//  public static void main(String[] args){
//      Scanner scanner = new Scanner(System.in);
//      System.out.print("Kelime giriniz : ");
//      String kelime = scanner.nextLine().toLowerCase();
//
//      String ters = "";
//
//      char[] harfler = kelime.toCharArray();
//      for (int i=harfler.length-1; i>=0; i--){
//          ters += harfler[i];
//      }
//      if (kelime.equals(ters)){
//          System.out.println("YES");
//      }
//      else {
//          System.out.println("NO");
//      }
//  }
//
//
//}