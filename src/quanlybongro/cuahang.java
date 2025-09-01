/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quanlybongro;

/**
 *
 * @author HO TUNG DUONG
 */


import java.util.Scanner;


public class cuahang {
    private String ma;
    private String ten;
    private String diaChi;
    private double doanhThu;

    public cuahang() {
    }

    public cuahang(String ma, String ten, String diaChi, double doanhThu) {
        this.ma = ma;
        this.ten = ten;
        this.diaChi = diaChi;
        this.doanhThu = doanhThu;
    }

    // getters / setters
    public String getMa() { return ma; }
    public void setMa(String ma) { this.ma = ma; }

    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }

    public String getDiaChi() { return diaChi; }
    public void setDiaChi(String diaChi) { this.diaChi = diaChi; }

    public double getDoanhThu() { return doanhThu; }
    public void setDoanhThu(double doanhThu) { this.doanhThu = doanhThu; }

    // nhập thông tin (rất đơn giản)
    public void nhap(Scanner sc) {
        System.out.print("Mã cửa hàng: ");
        this.ma = sc.nextLine().trim();

        System.out.print("Tên cửa hàng: ");
        this.ten = sc.nextLine().trim();

        System.out.print("Địa chỉ: ");
        this.diaChi = sc.nextLine().trim();

        System.out.print("Doanh thu (số, ví dụ 1200000): ");
        String s = sc.nextLine().trim();
        try {
            this.doanhThu = Double.parseDouble(s);
        } catch (Exception e) {
            this.doanhThu = 0;
        }
    }

    // hiển thị
    public void hienThi() {
        System.out.printf("Mã: %s | Tên: %s | Địa chỉ: %s | Doanh thu: %.2f%n",
                ma, ten, diaChi, doanhThu);
    }

    // demo main đơn giản
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Bạn muốn nhập bao nhiêu cửa hàng? ");
        int n;
        try {
            n = Integer.parseInt(sc.nextLine().trim());
            if (n <= 0) n = 1;
        } catch (Exception e) {
            n = 1;
        }

        cuahang[] ds = new cuahang[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("---- Nhập cửa hàng %d ----%n", i+1);
            ds[i] = new cuahang();
            ds[i].nhap(sc);
        }

        System.out.println("\n---- Danh sách cửa hàng ----");
        for (cuahang c : ds) c.hienThi();

        sc.close();
    }
}


