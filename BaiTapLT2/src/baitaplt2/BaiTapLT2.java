/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
// Vũ Ngọc Thảo Ngân 
// MSSV: 1350080167
// Lớp: 13_ĐH_CNTT2

package baitaplt2;
import java.util.Scanner;
import java.util.Arrays;

public class BaiTapLT2 {

    // Cau a: Nhap mang mot chieu cac so nguyen
   static void NhapMang(int a[])
    {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < a.length; i++)
        {
            System.out.print("a["+i+"] = ");
            a[i] = sc.nextInt();
        }
    }
   
   //Cau b: Xuat cac phan tu mang 
   static void Xuatmang(int a[]){
        for (int i = 0; i < a.length; i++)
            System.out.print(a[i] + " ");
   }
   // Cau c: Tim vi tri của mot so nguyen x trong mang
    static int TimKiem(int  a[], int x){ // câu c
        for(int i = 0; i < a.length; i++){
            if(a[i] == x)
                return i;
        }
        return -1;
    }
    // Cau d: Tìm gia tri lon nhat 
    static int GTMax(int a[]){  // câu d
        int max = a[0];
        for(int i = 0; i < a.length; i++){
            if(a[i] > max)
                max = a[i];
        }
        return max;
    }
    // Cau e: Tim gia tri nho nhat
    static int GTMin(int a[]){  // câu e
        int min = a[0];
        for(int i = 0; i < a.length; i++){
            if(a[i] < min)
                min = a[i];
        }
        return min;
    }
    // Cau f : Tim vi tri phan tu co gia tri lon nhat
    static int ViTriLonNhat(int a[]){  
        int vtmax = 0;
        for(int i = 0; i < a.length; i++){
            if(a[i] > a[vtmax])
                vtmax = i;
        }
        return vtmax;
    }
   
    //cau g: sap xep mang tang dan
    static void SapXep(int a[]){
        for(int i = 0; i < a.length; i++){
            Arrays.sort(a);
        }
    }
    
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao so tu nhien n: ");
        int n = sc.nextInt();
        int a[] = new int [n];
        NhapMang(a);
        System.out.print("Mang vua nhap la: ");
        Xuatmang(a);
        int x ; 
        Scanner timx = new Scanner(System.in);
        // Cau c
        System.out.print("\nNhap phan tu x can tim : ");
        x = timx.nextInt();
        int vt = TimKiem(a, x);
        if(vt != -1)
            System.out.print("\n Tim thay x tai vi tri: " + vt);
        else
            System.out.print("\nKhong tim thay vi tri x ");
        //cau d
        int max = GTMax(a); 
        System.out.print("\nGia tri lon nhat trong mang la:" + max);
        //cau e
        int min = GTMin(a); 
        System.out.print("\nGia tri nho nhat trong mang la:" + min);
        // cau f
        int vtmax = ViTriLonNhat(a);
        System.out.print("\nVi tri phan tu co gia tri lon nhat trong mang la:" + vtmax);
        //Cau g
        SapXep(a);
        System.out.print("\nMang vua duoc sap xep theo tt tang dan la: ");
        Xuatmang(a);
        
    }
}