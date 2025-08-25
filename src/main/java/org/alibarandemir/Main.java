package org.alibarandemir;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scn= new Scanner(System.in);

        System.out.println("Kaç km gidildi?");
        float km = scn.nextFloat();

        int openFee=10;
        float amountPerKm=2.20f;

        float total= km*amountPerKm+openFee>20 ? km*amountPerKm+openFee :20;
        System.out.println("Toplam ücret: " + total);

    }
}