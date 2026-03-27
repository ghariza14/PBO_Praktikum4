/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum4;

/**
 *
 * @author GHARIZA
 */
import java.util.*;

import java.util.ArrayList;

public class MainPegawai {
    public static void main(String[] args) {
        // Pegawai SDM
        Pegawai p1 = new Pegawai("012110", "Uchiha Itachi", "SDM");
        Pegawai p1b = new Pegawai("012111", "Uchiha Sasuke", "SDM");
        Pegawai p2 = new Pegawai("012112", "Hatake Kakashi", "SDM");
        Pegawai p3 = new Pegawai("012113", "Haruno Sakura", "SDM");

        // Pegawai Keuangan
        Pegawai k1 = new Pegawai("022210", "Nara Shikamaru", "Keuangan");
        Pegawai k2 = new Pegawai("022211", "Yamanaka Ino", "Keuangan");

        // Pegawai Produksi
        Pegawai pr1 = new Pegawai("032310", "Rock Lee", "Produksi");
        Pegawai pr2 = new Pegawai("032311", "Might Guy", "Produksi");

        ArrayList<Pegawai> listSDM = new ArrayList<>();
        listSDM.add(p1);
        listSDM.add(p1b);
        listSDM.add(p2);
        listSDM.add(p3);

        ArrayList<Pegawai> listKeuangan = new ArrayList<>();
        listKeuangan.add(k1);
        listKeuangan.add(k2);

        ArrayList<Pegawai> listProduksi = new ArrayList<>();
        listProduksi.add(pr1);
        listProduksi.add(pr2);

        System.out.println("--- Departemen SDM ---");
        for(Pegawai pegawai : listSDM) {
            System.out.println("ID: " + pegawai.getId());
            System.out.println("Nama: " + pegawai.getNama());
            System.out.println("Departemen: " + pegawai.getDepartemen());
        }

        System.out.println("\n--- Departemen Keuangan ---");
        for(Pegawai pegawai : listKeuangan) {
            System.out.println("ID: " + pegawai.getId());
            System.out.println("Nama: " + pegawai.getNama());
            System.out.println("Departemen: " + pegawai.getDepartemen());
        }

        System.out.println("\n--- Departemen Produksi ---");
        for(Pegawai pegawai : listProduksi) {
            System.out.println("ID: " + pegawai.getId());
            System.out.println("Nama: " + pegawai.getNama());
            System.out.println("Departemen: " + pegawai.getDepartemen());
        }
    }
}