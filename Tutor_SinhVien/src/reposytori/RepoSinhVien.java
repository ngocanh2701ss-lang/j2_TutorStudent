/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package reposytori;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import model.SinhVien;
import util.DBConnect;

/**
 *
 * @author trang fpt
 */
public class RepoSinhVien {// bep nau-> chuc nang

    private Connection con = null;// bien ket noi sql
    private PreparedStatement ps = null;// xem slide 6
    private ResultSet rs = null;// tap ket qua
    private String sql = null;
    // select, insert, update, delete.

    public RepoSinhVien() {
        con = DBConnect.getConnection();
    }

    // vo cung quan trong -> load toan bo du lieu
    public ArrayList<SinhVien> getAll() {
        sql = "select id,ho_ten,ngay_sinh,dia_chi from sinh_vien";
        ArrayList listSV = new ArrayList();
        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();// select
            while (rs.next()) {
                int id;
                String ten, dc;
                LocalDate ns;
                id = rs.getInt(1);
                //id=rs.getInt("id");
                ten = rs.getString(2);
                dc = rs.getString(4);
                ns = LocalDate.parse(rs.getString(3));
                listSV.add(new SinhVien(id, ten, ns, dc));
            }// close while
            return listSV;
        } catch (Exception e) {// k lay dl
            System.out.println("k lay duoc dl tu sql");
            return null;
        }
    }
  public ArrayList<SinhVien> sortByNgaySinh() {
        sql = "select * from sinh_vien--getAll\n" +
"order by ngay_sinh desc--asc";
        ArrayList listSV = new ArrayList();
        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();// select
            while (rs.next()) {
                int id;
                String ten, dc;
                LocalDate ns;
                id = rs.getInt(1);
                //id=rs.getInt("id");
                ten = rs.getString(2);
                dc = rs.getString(4);
                ns = LocalDate.parse(rs.getString(3));
                listSV.add(new SinhVien(id, ten, ns, dc));
            }// close while
            return listSV;
        } catch (Exception e) {// k lay dl
            System.out.println("k lay duoc dl tu sql");
            return null;
        }
    }
    
    public boolean insertSinhVien(SinhVien sNew) {
        sql = "insert into sinh_vien(ho_ten, ngay_sinh,dia_chi) values\n"
                + "(?,?,?)";
        // SinhVien s=null;
        try {
            ps = con.prepareStatement(sql);
            ps.setObject(1, sNew.getTen());
            ps.setObject(2, sNew.getNgaySinh());
            ps.setObject(3, sNew.getDiaChi());
            ps.executeUpdate();// insert/update/delete
            return true;
        } catch (Exception e) {
            e.printStackTrace();// loi he thong
            return false;
        }
    }

    public SinhVien findById(int id_Tim) {
        sql = "select * from sinh_vien\n"
                + "where id=?";
        SinhVien s = null;
        try {
            ps = con.prepareStatement(sql);
            ps.setObject(1, id_Tim);
            rs = ps.executeQuery();// select
            if (rs.next()) {
                int id;
                String ten, dc;
                LocalDate ns;
                id = rs.getInt(1);
                //id=rs.getInt("id");
                ten = rs.getString(2);
                dc = rs.getString(4);
                ns = LocalDate.parse(rs.getString(3));
                s = new SinhVien(id, ten, ns, dc);
            }//close if
            return s;
        } catch (Exception e) {
            return null;
        }
    }

    public boolean deleteSinhVien(int id_Xoa) {
        sql = "delete from sinh_vien \n"
                + "where id=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setObject(1, id_Xoa);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean updateSinhVien(SinhVien s) {
        sql = "update sinh_vien set ho_ten=?,\n"
                + "ngay_sinh=?, dia_chi=?\n"
                + "where id=?";
        try {
            ps = con.prepareStatement(sql);
            ps.setObject(1, s.getTen());
            ps.setObject(2, s.getNgaySinh());
            ps.setObject(3, s.getDiaChi());
            ps.setObject(4, s.getId());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
