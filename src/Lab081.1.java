import java.util.Scanner;

public class Lab08 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ประกาศตัวแปร 
        int id;
        String firstname;
        String lastname;
        int mid;
        int fin;
        int hw;
        int total;
        char grade;

        // รับข้อมูลจากผู้ใช้งาน 
        System.out.println("This program to compute grade.");
        System.out.print("Enter student id: ");
        id = sc.nextInt();

        System.out.print("Enter firstname: ");
        firstname = sc.next();

        System.out.print("Enter lastname: ");
        lastname = sc.next();

        System.out.print("Enter midterm[30] : ");
        mid = sc.nextInt();

        System.out.print("Enter final[30] : ");
        fin = sc.nextInt();

        System.out.print("Enter homework[40] : ");
        hw = sc.nextInt();

        // คำนวณคะแนนรวม 
        total = mid + fin + hw;

        // ตรวจสอบเกรดด้วยเงื่อนไข (If-Else) 
        if (total >= 80) {
            grade = 'A';
        } else if (total >= 70) {
            grade = 'B';
        } else if (total >= 60) {
            grade = 'C';
        } else if (total >= 50) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // แสดงผลลัพธ์ (Grade Report) 
        System.out.println("----------------- Grade Report -----------------");
        System.out.println("ID : " + id);
        System.out.println("Name: " + firstname + " " + lastname);
        System.out.println("Midterm : " + mid);
        System.out.println("Final   : " + fin);
        System.out.println("Homework: " + hw);
        System.out.println("------------------------------------------------");
        System.out.println("Total : " + total);
        System.out.println("Grade : " + grade);
        System.out.println("------------------------------------------------");

        sc.close(); // ปิดการทำงานของ Scanner 
    }
} 