/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LatihanUKK;

import java.util.Scanner;

/**
 *
 * @author Lab Studio
 */
public class KalkulatorSederhana{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=====KALKULATOR SEDERHANA=====");
        System.out.println("PILIH OPERASI : ");
        System.out.println("1.Penjumlahan");
        System.out.println("2.Pengurangan");
        System.out.println("3.Perkalian");
        System.out.println("4.Pembagian");
        System.out.println("\nMASUKAN PILIHAN (1-4) : ");
        
        int pilih = input.nextInt();
        System.out.println("MASUKKAN ANGKA ke-1 : ");
        double angka1 = input.nextDouble();
        System.out.println("MASUKKAN ANGKA ke-2 : ");
        double angka2 = input.nextDouble();
        
        double hasil;
        
        switch(pilih){
            case 1:
                hasil = angka1 + angka2;
                System.out.println("\nHASIL PENJUMLAHAN : " + hasil);
                break;
            case 2:
                hasil = angka1 - angka2;
                System.out.println("\nHASIL PENGURANGAN : " + hasil);
                break;
            case 3:
                hasil = angka1 * angka2;
                System.out.println("\nHASIL PERKALIAN : " + hasil);
                break;
            case 4:
                hasil = angka1 / angka2;
                System.out.println("\nHASIL PEMBAGIAN : " + hasil);
        }
    }
}
