/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasUKK3;

import java.util.Scanner;

/**
 *
 * @author Lab Studio
 */
public class PendaftaranAnggotaGym {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int totalAnggota = 0;
        String lanjut;
       
        System.out.println("=====PENDAFTARAN ANGGOTA GYM=====\n");
        
        do{
            System.out.println("Masukkan Nama Anggota : ");
            String nama = input.nextLine();
            totalAnggota++;
            
            System.out.println("Daftar Anggota Lagi? (ya/tidak) : ");
            lanjut = input.nextLine();
            
        }while (lanjut.equalsIgnoreCase("ya"));
        
        System.out.println("\n-------------------------------------");
        System.out.println("Total Anggota Yang DiDaftarkan : " + totalAnggota);
    }
}
