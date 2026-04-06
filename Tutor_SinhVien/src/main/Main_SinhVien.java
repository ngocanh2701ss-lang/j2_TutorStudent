/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.awt.BorderLayout;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import model.SinhVien;
import reposytori.RepoSinhVien;

/**
 *
 * @author trang fpt
 */
public class Main_SinhVien {

    public static RepoSinhVien repo = new RepoSinhVien();
    public static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        int chon;
        do {
            System.out.println("----------------menu------");
            System.out.println("1. InDL");
            System.out.println("2. them");
            System.out.println("3. sua");
            System.out.println("4. xoa");
            System.out.println("5. tim kiem");
            System.out.println("6. sap xep");
            System.out.println("0: thoat");
            System.out.println("-------------------------");
            System.out.println("moi chon menu: ");
            chon = Integer.parseInt(scan.nextLine());
            switch (chon) {
                case 2 ->
                    them();
                case 3 ->
                    sua();
                case 4 ->
                    xoa();
                case 1 ->
                    inDS();
                case 5 ->
                    timTheoID();
                case 6 -> sapXep();    
                case 0 ->
                    System.out.println("nhap 0 de dung ct");
                default ->
                    System.out.println("ban chon sai menu: ");
            }
        } while (chon != 0);// mong muon chon 0  
    } //close main

    public static void inDS() {
        ArrayList<SinhVien> listSV = repo.getAll();
        for (SinhVien x : listSV) {
            System.out.println(x);
        }
    }
    public static void sapXep(){
        ArrayList<SinhVien> listSV = repo.sortByNgaySinh();
        for (SinhVien x : listSV) {
            System.out.println(x);
        }
    }

    public static void them() {
        // muon duoc them thi phai co sinh vien moi
        //->nhap
        SinhVien s = new SinhVien();
        s.nhap();
        if (repo.insertSinhVien(s)) {
            System.out.println("them moi thanh cong: ");
            System.out.println("ds sau khi them: ");
            //load toan bo dl
            inDS();
        } else// k them duoc
        {
            System.out.println("them that bai: ");

        }
    }

    public static void sua() {
        int id;
        System.out.println("moi nhap id sv can sua: ");
        id = Integer.parseInt(scan.nextLine());
        SinhVien s = repo.findById(id);
        if (s == null) {
            System.out.println("k tim thay doi tuong can sua: ");
        } else {// tim thay - > update
            System.out.println("doi tuong truoc khi sua: ");
            System.out.println(s);
            // nhap lai cac gia tri, neu k sua thi enter bo qua.
//            String ten,dc;
//            LocalDate ns;
            s.nhap();
            if (repo.updateSinhVien(s)) {
                System.out.println("update thanh cong: ");
                inDS();
            } else {
                System.out.println("update that bai: ");
            }

        }

    }

    public static void xoa() {
        // b1: tim doi tuong can xoa
        // b2: neu tim thay thi xoa
        System.out.println("moi nhap id can xoa: ");
        int id = Integer.parseInt(scan.nextLine());
        SinhVien s = repo.findById(id);
        if (s != null) {// tim thay
            if (repo.deleteSinhVien(id)) {
                System.out.println("xoa thanh cong: ");
                System.out.println("ds sau khi xoa: ");
                inDS();
            } else// false
            {
                System.out.println("xoa that bai: ");
            }
        }// close if
        else// s==null
        {
            System.out.println("k tim thay doi tuong can xoa");
        }

    }

    public static void timTheoID() {
        System.out.println("moi nhap id sinh vien can tim: ");
        int id = Integer.parseInt(scan.nextLine());
        SinhVien s = repo.findById(id);
        if (s == null) {
            System.out.println("k tim thay sv co id vua nhap");
        } else {
            System.out.println("tim thay sv: ");
            System.out.println(s);
        }
    }
}
