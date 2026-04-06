/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/**
 *
 * @author trang fpt
 */
public class SinhVien {

    private int id;
    private String ten;
    private LocalDate ngaySinh;
    private String diaChi;

    public SinhVien() {
    }

    

    public SinhVien(int id, String ten, LocalDate ngaySinh, String diaChi) {
        this.id = id;
        this.ten = ten;
        this.ngaySinh = ngaySinh;
        this.diaChi = diaChi;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public LocalDate getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(LocalDate ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    @Override
    public String toString() {
        return "SinhVien{" + "id=" + id + ", ten=" + ten + ", ngaySinh=" + ngaySinh + ", diaChi=" + diaChi + '}';
    }


    public void nhap() {
        // id nhap??? k nhap vi id tu sinh
        Scanner scan = new Scanner(System.in);

        System.out.println("moi nhap ho ten sv: ");
        this.ten = scan.nextLine();
        // tu check ten k co so, k co ky tu dac biet
        //Pten=[a-zA-Z ]+
        while (true) {
            try {// dung
                System.out.println("moi nhap ngay sinh (yyyy-MM-dd):");
                String ngay;
                ngay=scan.nextLine();
                DateTimeFormatter fm=DateTimeFormatter.ofPattern("yyyy-MM-dd");
                this.ngaySinh=LocalDate.parse(ngay,fm);
                break;
            } catch (Exception e) {// sai
                System.out.println("ngay sinh sai dinh dang yyyy-MM-dd");
            }
        }//close while
        System.out.println("moi nhap dia chi: ");
        this.diaChi=scan.nextLine();
    }

}
