/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasUKK2;

import java.util.Scanner;

/**
 *
 * @author Lab Studio
 */
public class VotingKetuaOsis {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int suaraA = 0;
        int suaraB = 0;
        String pilihan;
        
        System.out.println("=====PROGRAM VOTING KETUA OSIS=====");
        System.out.println("(Ketik 'selesai' Untuk Mengakhiri)\n");
        
        do{
            System.out.println("Masukkan Pilihan Anda (A/B): ");
            pilihan = input.nextLine();
            if(pilihan.equalsIgnoreCase("A")){
                suaraA++;
            }else if(pilihan.equalsIgnoreCase("B")){
                suaraB++;
            }else if(!pilihan.equalsIgnoreCase("selesai")){
                System.out.println("Pilihan Tidak Valid! Masukkan hanya A, b, atau selesai");
            }
        }while(!pilihan.equalsIgnoreCase("selesai"));
        System.out.println("\n--------------------------");
        System.out.println("HASIL HITUNG CEPAT : ");
        System.out.println("Total Suara Kandidat A : " + suaraA);
        System.out.println("Total Suara Kandidat B : " + suaraB);
    }
}
